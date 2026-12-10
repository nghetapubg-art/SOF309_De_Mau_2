package vn.sof309.demau2.service;

/** Calculates the unit price for an electricity consumption amount. */
public class DienService {

    public int tinhDonGia(int soKwh) {
        if (soKwh < 0) {
            throw new IllegalArgumentException("Số kWh không được nhỏ hơn 0.");
        }
        if (soKwh <= 50) {
            return 1_800;
        }
        if (soKwh <= 100) {
            return 2_000;
        }
        return 2_500;
    }
}
