//public class String and static {
//    public static void main(String[] args){
//        StringBuffer sb = new StringBuffer("Hello everyone ");
//        sb.capacity();
//        sb.append("and welcome");
//        sb.charAt(4);
////        sb.deleteCharAt(7);
//        sb.insert(0,"ayeeee ");
////        sb.reverse();
//        StringBuffer copy = new StringBuffer(sb);
//        String str = sb.toString();
//
//        System.out.println(sb);
//        System.out.println(copy.deleteCharAt(7));
//        System.out.println(copy.reverse());
//        System.out.println(sb);
//
//    }
//}
class Mobile{
    String brand;
    int price;
    static String name;
    public void show(){
        System.out.println(name + brand + ": " + price);
    }

}
public class Stringandstatic {
    public static void main(String[] a) {
        Mobile.name = "Smartphone";
        Mobile obj1 = new Mobile();
        obj1.brand = "Apple";
        obj1.price = 800000;

        Mobile obj2 = new Mobile();
        obj2.brand = "MSI";
        obj2.price = 50000;

        obj1.show();
        obj2.show();

    }
}




