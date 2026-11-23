package by.vsu.servlet;

import by.vsu.dto.Cart;
import by.vsu.exception.ServiceException;
import by.vsu.model.CartItem;
import by.vsu.model.User;
import by.vsu.service.CartService;
import by.vsu.service.OrderService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/cart/*")
public class CartServlet extends HttpServlet {
    private final CartService cartService = new CartService();
    private final OrderService orderService = new OrderService();

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String path = request.getPathInfo();
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        if (path == null || path.isEmpty() || "/".equals(path)) {
            if (user == null) {
                response.sendRedirect(request.getContextPath() + "/auth");
                return;
            }
            Cart cart = cartService.getCartOfUser(user.getUserId());
            request.setAttribute("user", user);
            request.setAttribute("cart", cart);
            String cartError = (String) session.getAttribute("cartError");
            if (cartError != null) {
                request.setAttribute("cartError", cartError);
                session.removeAttribute("cartError");
            }
            request.getRequestDispatcher("/WEB-INF/views/cart.jsp").forward(request, response);
            return;
        }
        if ("/checkout".equals(path)) {
            if (user == null) {
                response.sendRedirect(request.getContextPath() + "/profile");
                return;
            }
            Cart cart = cartService.getCartOfUser(user.getUserId());
            if (cart == null) {
                response.sendRedirect(request.getContextPath() + "/");
                return;
            }
            String checkoutError = (String) session.getAttribute("checkoutError");
            if (checkoutError != null) {
                request.setAttribute("checkoutError", checkoutError);
                session.removeAttribute("checkoutError");
            }
            request.setAttribute("cart", cart);
            request.getRequestDispatcher("/WEB-INF/views/checkout.jsp").forward(request, response);
            return;
        }
        request.getRequestDispatcher("/WEB-INF/views/error/notFound.jsp").forward(request, response);
    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String path = request.getPathInfo();
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        if ("/action".equals(path)) {
            String action = request.getParameter("action");
            String strProductId = request.getParameter("productId");
            if (user == null) {
                response.sendRedirect(request.getContextPath() + "/auth");
                return;
            }

            int productId;
            try {
                productId = Integer.parseInt(strProductId);
            } catch (NumberFormatException e) {
                response.sendRedirect(request.getContextPath());
                return;
            }
            try {
                if ("+".equals(action)) {
                    cartService.increaseValueInCart(user.getUserId(), productId, 1);
                } else if ("-".equals(action)) {
                    cartService.decreaseValueInCart(user.getUserId(), productId, 1);
                }
            } catch (ServiceException e) {
                session.setAttribute("cartError", e.getMessage());
            }

            response.sendRedirect(request.getContextPath() + "/cart");
            return;
        }
        if("/checkout-check".equals(path)) {
            if (user == null) {
                response.sendRedirect(request.getContextPath() + "/");
                return;
            }
            String address = request.getParameter("address");
            int orderId = -1;
            try {
                orderId = orderService.create(user.getUserId(), address);
                session.setAttribute("info", "Ваш заказ #" + orderId + " успешно оформлен.");
                response.sendRedirect(request.getContextPath() + "/profile");
                return;
            } catch (ServiceException e) {
                session.setAttribute("checkoutError", e.getMessage());
                response.sendRedirect(request.getContextPath() + "/cart/checkout");
                return;
            }
        }
        response.sendRedirect(request.getContextPath() + "/");
    }
}
