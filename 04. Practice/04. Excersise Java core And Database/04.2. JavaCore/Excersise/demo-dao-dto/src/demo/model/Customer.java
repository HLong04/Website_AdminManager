package demo.model;

public class Customer {
	private String soCMND;
	private String tenKH;
	private String gaDen;
	private double giaTien;

	public String getSoCMND() {
		return soCMND;
	}

	public void setSoCMND(String soCMND) {
		this.soCMND = soCMND;
	}

	public String getTenKH() {
		return tenKH;
	}

	public void setTenKH(String tenKH) {
		this.tenKH = tenKH;
	}

	public String getGaDen() {
		return gaDen;
	}

	public void setGaDen(String gaDen) {
		this.gaDen = gaDen;
	}

	public double getGiaTien() {
		return giaTien;
	}

	public void setGiaTien(double giaTien) {
		this.giaTien = giaTien;
	}

	public Customer(String soCMND, String tenKH, String gaDen, double giaTien) {
		super();
		this.soCMND = soCMND;
		this.tenKH = tenKH;
		this.gaDen = gaDen;
		this.giaTien = giaTien;
	}

	@Override
	public String toString() {
		return String.format(
				"{\n  \"soCMND\": \"%s\",\n  \"tenKH\": \"%s\",\n  \"gaDen\": \"%s\",\n  \"giaTien\": %.0f\n}", soCMND,
				tenKH, gaDen, giaTien);
	}
}
