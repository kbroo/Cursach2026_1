package by.vsu.servlet;

import by.vsu.exception.ServiceException;
import by.vsu.model.Product;
import by.vsu.model.enums.Category;
import by.vsu.service.ProductService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.*;

@WebServlet("")
public class MainServlet extends HttpServlet {
    private final ProductService productService = new ProductService();

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String search = request.getParameter("search");
        String searchCategory = request.getParameter("category");

        if (search == null) search = "";
        if (searchCategory == null) searchCategory = "";

        List<Product> products;
        try {
            if (search.trim().isEmpty() && searchCategory.trim().isEmpty())
                products = productService.getAvailableProducts();
            else if (search.trim().isEmpty())
                products = productService.getByCategory(searchCategory);
            else if (searchCategory.trim().isEmpty())
                products = productService.getLikeName(search);
            else
                products = productService.getLikeNameAndCategory(search, searchCategory);
        } catch (ServiceException e) {
            request.setAttribute("categories", Category.values());
            request.setAttribute("isCatalogPage", true);
            request.setAttribute("searchValue", search);
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("index.jsp").forward(request, response);
            return;
        }
        request.setAttribute("categories", Category.values());
        request.setAttribute("isCatalogPage", true);
        request.setAttribute("searchValue", search);
        request.setAttribute("products", products);
        request.setAttribute("searchQuery", search != null ? search : "");

        request.getRequestDispatcher("index.jsp").forward(request, response);
    }
}
