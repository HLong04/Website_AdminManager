package demo.main;

import demo.dao.CustomerDAO;
import demo.dao.CustomerDAOImpl;
import demo.model.Customer;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
	private static CustomerDAO dao = new CustomerDAOImpl();
	private static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) throws SQLException {
		while (true) {
			System.out.println("\n===== QUẢN LÝ MUA VÉ TÀU =====");
			System.out.println("1. Thêm khách hàng mới");
			System.out.println("2. Hiển thị danh sách khách hàng");
			System.out.println("3. Tìm khách hàng theo CMND");
			System.out.println("4. Thanh toán (Xóa khách đã mua vé)");
			System.out.println("5. Sửa thông tin khách hàng");
			System.out.println("0. Thoát");
			System.out.print("Chọn chức năng: ");

			int n = Integer.parseInt(sc.nextLine());
			switch (n) {
			case 1:
				add();
				break;
			case 2:
				getAll();
				break;
			case 3:
				find();
				break;
			case 4:
				delete();
				break;
			case 5:
				update();
				break;
			case 0:
				System.exit(0);
			default:
				System.out.println("Lựa chọn không hợp lệ!");
			}
		}
	}

	private static void add() throws SQLException {
		System.out.println("Thêm mới 1 khách hàng: \n");
		System.out.print("Nhập số CMND: ");
		String soCMND = sc.nextLine();
		System.out.print("Nhập tên khách hàng: ");
		String tenKH = sc.nextLine();
		System.out.print("Nhập ga đến: ");
		String gaDen = sc.nextLine();
		System.out.print("Nhập giá vé: ");
		double giaTien = Double.parseDouble(sc.nextLine());
		if (dao.addCustomer(new Customer(soCMND, tenKH, gaDen, giaTien))) {
			System.out.println("Thêm mới thành công!");
		} else {
			System.out.println("Thêm mới thất bại!");
		}
	}

	private static void getAll() throws SQLException {
		System.out.println("Hiển thị list khách hàng: \n");
		List<Customer> listCustomers = dao.getAllCustomers();
		for (Customer c : listCustomers) {
			System.out.println(c);
		}
	}

	private static void find() throws SQLException {
		System.out.print("Nhập số CMND cần tìm: ");
		String soCMND = sc.nextLine();
		Customer customer = dao.findByCMND(soCMND);
		if (customer != null) {
			System.out.println("Kết quả hiển thị:\n" + customer.toString());
		} else {
			System.out.println("Không tìm thấy!!!");
		}
	}

	private static void delete() throws SQLException {
		System.out.print("Nhấn số CMND đã mua vé: ");
		String soCMND = sc.nextLine();
		if (dao.deleteCustomer(soCMND)) {
			System.out.println("Đã xoá khách hàng");
		} else {
			System.out.println("Không thể xoá!!! (Có thể khách hàng không tồn tại)");
		}
	}

	private static void update() throws SQLException {
		System.out.print("Nhập số CMND của khách hàng cần cập nhật: ");
		String soCMND = sc.nextLine();
		if (dao.findByCMND(soCMND) == null) {
			System.out.println("Khách hàng không tồn tại!!");
			return;
		}
		System.out.print("Nhập số CMND mới: ");
		String soCMNDNew = sc.nextLine();
		System.out.print("Nhập tên khách hàng mới: ");
		String tenKHNew = sc.nextLine();
		System.out.print("Nhập ga đến mới: ");
		String gaDenNew = sc.nextLine();
		System.out.print("Nhập số tiền vé mới: ");
		double giaTienNew = Double.parseDouble(sc.nextLine());

		if (dao.updateCustomer(soCMND, new Customer(soCMNDNew, tenKHNew, gaDenNew, giaTienNew))) {
			System.out.println("Cập nhật thành công");
		} else {
			System.out.println("Cập nhật thất bại!");
		}
	}
}