import java.util.Scanner;
 class ApnaKhet{

    // tractor disel kharcha
    public static int tractorKharcha(int ghante) {
        return ghante * 315;
    }

// pani wala engin kharcha
public static int engineKharcha(int ghante) {
    return ghante * 100;

}

// bijli wali motor kharcha
public static int motorKharcha(int ghante){
    return ghante * 40;


    }

    public static int totalKharcha(int tractor, int engine, int motor, int beej, int khaad, int mazdoor){
        return tractor + engine + motor + beej + khaad + mazdoor;

    }



    // mandi kharcha 
    public static int mandiKamai(int quintel, int rate){
        return quintel * rate;
    }

    //profit kitna hua
    public static int profitNikaalo(int kamai, int kharcha){
        return kamai * kharcha;

    } 

    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);

        System.out.println("========== APNA KHET - FASAL HISAB ==========");
        System.out.print("kisan ka Naam: ");
        String naam = sc.nextLine();
        System.out.print("Fasal ka naam (Gehu/Dhaan/Sarma): ");
        String fasal = sc.nextLine();


        System.out.println("\n--- KHARCHA DALO ---");
        System.out.print("Tractor kitne ghante chala? ");
        int tGhante = sc.nextInt();
        System.out.print("Pani wala Engine kitne ghante chala? ");
        int eGhante = sc.nextInt();
        System.out.print("Bijli wali motor kitne ghante chali? ");
        int mGhante = sc.nextInt();
        System.out.print("Beej kitne ka aya? ");
        int beej = sc.nextInt();
        System.out.print("khaad kithe RS ki aayi? ");
        int khaad = sc.nextInt();
        System.out.print("Mazdoor ko kitne RS diye? ");
        int mazdoor = sc.nextInt();

        System.out.println("\n--- MANDI ME BIKRI ---");
        System.out.print("Fasal kitne Quintal hui? ");
        int quintal = sc.nextInt();
        System.out.print("Mandi me Rate kya mila (per quintel)? ");
        int rate = sc.nextInt();

        int t1 = tractorKharcha(tGhante);
        int t2 = engineKharcha(eGhante);
        int t3 = motorKharcha(mGhante);
        int totalK = totalKharcha(t1, t2, t3, beej, khaad, mazdoor);
        int kamai = mandiKamai(quintal, rate);
        int profit = profitNikaalo(kamai, totalK);

        System.out.println("\n========== HISAB ==========");
        System.out.println("Kisan: " + naam + " | Fasal: " + fasal);
        System.out.println("Tractor Kharcha: " + t1 + " RS");
        System.out.println("Engine Kharcha: " + t2 + " Rs");
        System.out.println("Motor Kharcha: " + t3 + " Rs");
        System.out.println("Beej: " + beej + " Rs | Khaad: " + khaad + " Rs | Mazdoor: " + mazdoor + " Rs");
        System.out.println("----------------------------------------");
        System.out.println("TOTAL KHARCHA: " + totalK + " Rs");
        System.out.println("TOTAL LAMAI (Mandi): " + kamai + " Rs");
        System.out.println("----------------------------------------");

        if (profit > 0) {
            System.out.println("PROFIT: " + profit + " Rs - Oh blle mama! Fayda hogiya!");
        
        }else if (profit < 0) {
            System.out.println("LOSS: " + profit + " Rs - Mama oye, nuksaan ho giya, waheguru mahr kari!");

        }else {
            System.out.println("Na Profit Na Loss - Brabar ho giya!");

        }
        System.out.println("=================================");
        sc.close();



    }

}