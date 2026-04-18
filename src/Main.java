// Driver class
// This class tests the Abstract Factory pattern.

public class Main {
    public static void main(String[] args) {
        // Create a casual outfit
        GarmentFactory casualFactory = new CasualFactory();

        Top casualTop = casualFactory.createTop();
        Pants casualPants = casualFactory.createPants();
        Shoes casualShoes = casualFactory.createShoes();

        System.out.println("Casual Outfit:");
        casualTop.wear();
        casualPants.wear();
        casualShoes.wear();

        System.out.println();

        // Create a professional outfit
        GarmentFactory professionalFactory = new ProfessionalFactory();

        Top professionalTop = professionalFactory.createTop();
        Pants professionalPants = professionalFactory.createPants();
        Shoes professionalShoes = professionalFactory.createShoes();

        System.out.println("Professional Outfit:");
        professionalTop.wear();
        professionalPants.wear();
        professionalShoes.wear();

        System.out.println();

        // Create a party outfit
        GarmentFactory partyFactory = new PartyFactory();

        Top partyTop = partyFactory.createTop();
        Pants partyPants = partyFactory.createPants();
        Shoes partyShoes = partyFactory.createShoes();

        System.out.println("Party Outfit:");
        partyTop.wear();
        partyPants.wear();
        partyShoes.wear();
    }
}