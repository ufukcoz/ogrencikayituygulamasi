
package ogrencikayituygulamasi;

import java.util.Scanner;

public class Ogrencikayituygulamasi {


    public static void main(String[] args) {
      Table ht=new Table(5);
      Scanner scan=new Scanner(System.in);
        int numara;
        double ortalama;
        String ad,durum;
        
         int seçim=menu();
        
        while(seçim!=0){
        
            switch(seçim){
                case 1:System.out.println("eklenecek ogrenci bilgilerini giriniz ");
                    System.out.print("numara : ");numara=scan.nextInt();
                    System.out.print("ad : ");ad=scan.next();
                    System.out.print("ortalama : ");ortalama=scan.nextInt();
                    ht.ekle(numara, ad, ortalama);
                    System.out.println(numara+ " Numarali ogrenci eklendi");
                    break;
                case 2: System.out.println("silinecek ogrenci nosunu giriniz ");
                    System.out.print("numara : ");numara=scan.nextInt();
                    ht.sil(numara);
                    System.out.println(numara+ " Numarali ogrenci silindi");
                    break;
                case 3: ht.yazdir();
                        break;
                case 4:System.out.println("arayacaganiz ogrencinin numarasi");numara=scan.nextInt();
                ht.ara(numara);
                break;
                case 0:System.out.println("cikis yapiliyor");   
                       break;
                default:System.out.println("hatali secim yaptiniz");
                       break;
            }
            seçim=menu();
    }
        
        
        
    }
    
    private static int menu() {
        int seçim;
        Scanner scan=new Scanner(System.in);
        System.out.println("\n1-ekle");
        System.out.println("2-sil");
        System.out.println("3-yazdir");
        System.out.println("4-ara");
        System.out.println("0-cikis");
        System.out.println("seciminiz : ");
        seçim=scan.nextInt();
        return seçim;
    }
    
    
    }
