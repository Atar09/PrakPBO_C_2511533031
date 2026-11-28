
package shop.demo;

import shop.model.Voucher;

public class VoucherDemo {
    public static void main(String[] args) {

        // Voucher valid
        Voucher voucher1 = new Voucher.Builder("HEMAT20", 20)
                .minimumPurchase(100_000)
                .description("Diskon belanja 20%")
                .build();

        System.out.println("Voucher berhasil dibuat: " + voucher1.getCode());

        // Voucher tidak valid
        try {
            Voucher voucher2 = new Voucher.Builder("HEMAT60", 60)
                    .description("Diskon 60%")
                    .build();

        } catch (IllegalStateException e) {
            System.out.println("Gagal membuat voucher: " + e.getMessage());
        }
    }
}
