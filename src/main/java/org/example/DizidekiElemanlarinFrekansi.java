package org.example;

public class DizidekiElemanlarinFrekansi {
    public static void main(String[] args) {
        int[] dizi = {10, 20, 20, 10, 10, 20, 5, 20};
        boolean[] kontrol = new boolean[dizi.length]; // eleman sayılıp sayılmadığını takip eder

        System.out.println("Tekrar Sayıları");

        for (int i = 0; i < dizi.length; i++) {
            if (kontrol[i]) {
                continue; // bu eleman daha önce sayıldıysa atla
            }

            int sayac = 1;
            for (int j = i + 1; j < dizi.length; j++) {
                if (dizi[i] == dizi[j]) {
                    sayac++;
                    kontrol[j] = true; // tekrar eden eleman işaretlenir
                }
            }

            System.out.println(dizi[i] + " sayısı " + sayac + " kere tekrar edildi.");
        }

    }
}