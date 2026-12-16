public class PoliticalPartyTester{
    public static void main(String[] args){
        Leader leader1 = new Leader ("Connor Bembry", "Leader of the Opposition", 9);
        Leader leader2 = new Leader ("Owen Anderson");

        PoliticalParty coalitionParty = new PoliticalParty();
        PoliticalParty oppositionParty = new PoliticalParty("The Socialist Left", "Left-Wing", 27, 6, 11, 26.53, false, leader1);
        PoliticalParty newParty = new PoliticalParty("Strength and Reform", "Authoritarian Far-Right", 14.03, leader2);
   

        System.out.println(PoliticalParty.getNumParties() + " Parties");
        System.out.println(coalitionParty);
        System.out.println(oppositionParty);
        System.out.println(newParty);
    }
}