package web2;

import database.ProductDao;
import model.Product;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class ProductServlet extends HttpServlet {

	private ProductDao productDao;

	@Override
	public void init() throws ServletException {
		productDao = new ProductDao(); // Khởi tạo DAO 1 lần khi servlet chạy
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		List<Product> products = productDao.getAllProducts();
		request.setAttribute("products", products);

		String error = (String) request.getSession().getAttribute("error");
		if (error != null) {
			request.setAttribute("error", error);
			request.getSession().removeAttribute("error");
		}

		request.getRequestDispatcher("loginsuccess.jsp").forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");

		String deleteId = request.getParameter("deleteId");
		if (deleteId != null) {
			try {
				int id = Integer.parseInt(deleteId);
				productDao.deleteProduct(id);
			} catch (NumberFormatException ignored) {
			}
			response.sendRedirect("product");
			return;
		}

		String name = request.getParameter("productName");
		String priceStr = request.getParameter("productPrice");

		if (name == null || name.trim().isEmpty()) {
			request.getSession().setAttribute("error", "Vui lòng nhập tên sản phẩm.");
			response.sendRedirect("product");
			return;
		}

		if (priceStr == null || priceStr.trim().isEmpty()) {
			request.getSession().setAttribute("error", "Vui lòng nhập giá sản phẩm.");
			response.sendRedirect("product");
			return;
		}

		try {
			double price = Double.parseDouble(priceStr.replace(",", ""));
			Product product = new Product(name.trim(), price);
			productDao.insertProduct(product);
		} catch (NumberFormatException e) {
			request.getSession().setAttribute("error", "Giá sản phẩm không hợp lệ.");
		}

		response.sendRedirect("product");
	}
}
