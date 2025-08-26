
package ogrencikayituygulamasi;


public class Node {
    int numara; //key
    String ad;
    double ortalama;
    String durum;
    Node next;

    public Node(int numara, String ad, double ortalama) {
        this.numara = numara;
        this.ad = ad;
        this.ortalama = ortalama;
        this.durum=ortalama<50 ? "kaldi":"gecti";
        next=null;
    }

    public Node() {
        next=null;
    }
    

            }
