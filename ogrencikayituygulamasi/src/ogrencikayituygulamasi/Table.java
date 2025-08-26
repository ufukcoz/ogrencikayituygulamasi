
package ogrencikayituygulamasi;


public class Table {
 Node dizi[];
   int size;

    public Table(int size) {
        this.size = size;
        dizi=new Node[size];
        for(int i=0;i<size;i++){
            dizi[i]=new Node();//diziye gösterici düğümleri ekledik
        }
    
    
    }
    int indexÜret(int key){
       return key%size;
       
   }
   void ekle(int numara,String ad,double ortalama){
       int index=indexÜret(numara);
       Node eleman=new Node(numara,ad,ortalama);
       Node temp=dizi[index];
       while(temp.next!=null){
           temp=temp.next;
       }
       temp.next=eleman;
       System.out.println(eleman.ad+" eklendi");
   }
   void sil(int numara){
       boolean sonuc=false;
       int indis=indexÜret(numara);
       Node temp=dizi[indis];
       Node temp2=dizi[indis];
       
       if(temp.next==null){
           System.out.println(numara+" numarali ogrenci yok");
           sonuc=true;
       }else if(temp.next.next==null&&temp.next.numara==numara){
           sonuc=true;
           System.out.println("bu kisimdaki son ogrenci olan "+temp.next.ad+" silindi");
       temp.next=null;
       
       }else{
        
           
           while(temp.next!=null){
               temp2=temp;
               temp=temp.next;
               if(temp.numara==numara){
                   sonuc=true;
                   System.out.println(temp.ad+" silindi");
                   temp2.next=temp.next;
               }
           }
       }
       if(sonuc==false){
           System.out.println(numara+" numarali ogrenci yok");
       }
   }
   void yazdir(){
       System.out.println( "\nNumara\t" + "Ad\t" + "ortalama\t " + "durum" );
   
       for(int i=0;i<size;i++){
           Node temp=dizi[i];
           if(temp.next!=null)
               while(temp.next!=null){
                   System.out.println(temp.next.numara + "\t" +temp.next.ad + "\t"+temp.next.ortalama+"\t"+temp.next.durum);
                   temp=temp.next;
               }
               
           
       } 
  }
   void ara(int numara){
       boolean sonuc=false;
       int indis=indexÜret(numara);
       Node temp=dizi[indis];
      
       while(temp.next!=null){
           if(temp.next.numara==numara){
               sonuc =true;
               System.out.println();
               System.out.println(numara+" numarali ogrenci bilgileri :");
               System.out.println("Ad           : " + temp.next.ad);
               System.out.println("Ortalama     : " + temp.next.ortalama);
               System.out.println("Ad           : " + temp.next.durum);
               break;
           }
      temp=temp.next; }
       if(sonuc==false){
          System.out.println(numara+" numarali ogrenci yok");   
       }
}
}