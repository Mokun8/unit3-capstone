public class PoliticalPartyTester{
    public static void main(String[] args){
        Leader leader1 = new Leader ("Connor Bembry", "Leader of the Opposition", 9);
        Leader leader2 = new Leader ("Owen Anderson");
        Leader leader3 = new Leader ("Henry Ramirez");
        Leader leader4 = new Leader ("Evan Schalekamp");

        PoliticalParty coalitionParty = new PoliticalParty();
        PoliticalParty oppositionParty = new PoliticalParty("The Socialist Left", "Left-Wing", 31, 6, 11, 24.57, false, leader1);
        PoliticalParty oppositionB = new PoliticalParty("Christian Union", "Social conservative, Right-Wing", 10, 32, 19, 1.43, false, leader3);
        PoliticalParty oppositionC = new PoliticalParty("The Greens", "Collectivist, Far-Left", 7, 2, 6, 9.53, false, leader4);
        PoliticalParty newParty = new PoliticalParty("Strength and Reform", "Authoritarian Fringe-Right", 14.09, leader2);
   

        System.out.println(PoliticalParty.getNumParties() + " Parties");
        System.out.println(coalitionParty);
        System.out.println(oppositionParty);
        System.out.println(oppositionB);
        System.out.println(oppositionC);
        System.out.println(newParty);
    }
}