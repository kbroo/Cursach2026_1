package by.vsu.servlet;

import by.vsu.model.Order;
import by.vsu.model.User;
import by.vsu.service.OrderService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/profile/*")
public class ProfileServlet extends HttpServlet {
    private final OrderService orderService = new OrderService();
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = request.getPathInfo();
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/auth");
            return;
        }
        if (path == null || path.isEmpty() || "/".equals(path)) {
            String info = (String) session.getAttribute("info");
            if (info != null) {
                request.setAttribute("info", info);
                session.removeAttribute("info");
            }
            Order lastOrder = orderService.getLastUserOrder(user.getUserId());
            if (lastOrder != null) {
                request.setAttribute("order", lastOrder);
            }
            request.setAttribute("user", user);
            request.setAttribute("role", user.getUserRole().toString().toUpperCase());
            request.getRequestDispatcher("/WEB-INF/views/profile.jsp").forward(request, response);
            return;
        }
        if ("/orders".equals(path)) {
            List<Order> orders = orderService.getUserOrders(user.getUserId());
            request.setAttribute("orders", orders);
            if (orders.isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/");
                return;
            }
            request.getRequestDispatcher("/WEB-INF/views/orders.jsp").forward(request, response);
            return;
        }
        request.getRequestDispatcher("/WEB-INF/views/error/notFound.jsp").forward(request, response);
    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = request.getPathInfo();
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        if ("/logout".equals(path)) {
            if (user != null) {
                session.invalidate();
            }
            response.sendRedirect(request.getContextPath());
            return;
        }
        if ("/orders".equals(path)) {
            if (user == null) {
                response.sendRedirect(request.getContextPath() + "/auth");
                return;
            }
            response.sendRedirect(request.getContextPath() + "/profile/orders");
            return;
        }
        response.sendRedirect(request.getContextPath() + "/");
    }
}
