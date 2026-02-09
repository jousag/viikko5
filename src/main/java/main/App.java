package main;

import java.util.Scanner;

public class App 
{
    public static void main( String[] args )
    {
        Scanner sc = new Scanner(System.in);
        System.out.println( "Anna tehtaalle nimi:");
        String factoryName = sc.nextLine();
        Factory factory = new Factory(factoryName);

        boolean exit = false;
        while (!exit) {
            System.out.println("1) Lisää kone");
            System.out.println("2) Listaa kaikki koneet");
            System.out.println("0) Lopeta ohjelma");

            if(sc.hasNext()) {
                int i = sc.nextInt();
                sc.nextLine();

                switch (i) {
                    case 1:
                        System.out.println("Anna koneen tyyppi:");
                        String type = sc.nextLine();
                        System.out.println("Anna koneen malli:");
                        String model = sc.nextLine();
                        System.out.println("Anna työntekijän nimi:");
                        String workerName = sc.nextLine();
                        System.out.println("Anna työntekijän ammattinimike:");
                        String role = sc.nextLine();
                        Worker worker = new Worker(workerName, role);
                        Machine machine = new Machine(model, type, worker);
                        factory.addMachine(machine);
                        System.out.println("Kone lisätty!");
                        break;
                    case 2:
                        System.out.println("Tehtaasta " + factory.getName() + " löytyy seuraavat koneet:");
                        for (Machine item : factory.getMachines()) {
                            System.out.println(item.getMachineDetails());
                        }
                        break;
                    case 0:
                        exit = true;
                        System.out.println("Kiitos ohjelman käytöstä.");
                        break;
                    default: 
                        System.out.println("Tuntematon valinta, yritä uudelleen.");
                    }
            }
        }
        sc.close();
    }
}

