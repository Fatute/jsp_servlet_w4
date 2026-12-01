package ltweb.cart.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import ltweb.cart.data.ProductIO;
import ltweb.cart.model.Cart;
import ltweb.cart.model.LineItem;
import ltweb.cart.model.Product;

import java.io.IOException;

public class YourCart extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) {
            action = "shop";
        }

        String url = "/cartPages/index.jsp";

        if (action.equals("shop") || action.equals("continue")) {
            String path = getServletContext().getRealPath("/WEB-INF/products.txt");
            request.getSession().setAttribute("products", ProductIO.getAllProducts(path));
            url = "/cartPages/index.jsp";
        } else if (action.equals("AddToCart") || action.equals("cart") || action.equals("update")) {
            String productCode = request.getParameter("productCode");
            String quantityParam = request.getParameter("quantity");

            HttpSession session = request.getSession();
            Cart cart = (Cart) session.getAttribute("cart");

            String path = getServletContext().getRealPath("/WEB-INF/products.txt");
            Product product = ProductIO.getProduct(productCode, path);

            if (cart == null) {
                cart = new Cart();
            }

            int quantityInt;
            if (action.equals("remove")) {
                quantityInt = 0;
            } else if (quantityParam == null || quantityParam.trim().isEmpty()) {
                quantityInt = 1;
            } else {
                quantityInt = Integer.parseInt(quantityParam);
                if (quantityInt < 0) {
                    quantityInt = 1;
                }
            }

            if (product != null) {
                LineItem lineItem = new LineItem(product, quantityInt);

                if (quantityInt > 0) {
                    if (quantityParam == null && action.equals("AddToCart")) {
                        cart.addItem(lineItem);
                    } else if (quantityParam != null && action.equals("update")) {
                        cart.updateItem(lineItem);
                    }
                } else {
                    cart.removeItem(lineItem);
                }
            }
            session.setAttribute("cart", cart);
            url = "/cartPages/cart.jsp";
        } else if (action.equals("checkout")) {
            url = "/cartPages/checkout.jsp";
        }

        getServletContext().getRequestDispatcher(url).forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}
