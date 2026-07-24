public class m3 {

        String Brand;
        String Model;
        int Quantity;
        double Price;

        public m3( String B, String M, int Q, double P) {
            this.Brand = B;
            this.Model = M;
            this.Quantity = Q;
            this.Price = P;
        }

        public void display() {
            System.out.println("Brand: " + Brand);
            System.out.println("Model: " + Model);
            System.out.println("Quantity: " + Quantity);
            System.out.println("Price: " + Price);  
            System.out.println();
        }

        public static void main(String[] args) {
        m3 P1 = new m3("samsung","S25", 1 , 51990);
        m3 P2 = new m3("Asus ROG", "ROG PHONE 9", 1, 62995);

        P1.display();
        P2.display();


        }
    }
