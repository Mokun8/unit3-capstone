public class PoliticalParty {

private static int NumParties = 0;

private String name;
private String ideology;
private int numReps;
private int electionsWon;
private int electionsLost;
private double pollingAverage;
private boolean inCoalition;
private Leader leader;


   public PoliticalParty() {
     name = "Liberal Alliance";
     ideology = "Liberal Atlantiscm, Center-Right";
     numReps = 52;
     electionsWon = 15;
     electionsLost = 11;
     pollingAverage = 50.38;
     inCoalition = true;
     leader = new Leader("Milo Okun", "Prime Minister", 8);
     NumParties++;
     
      }
      
      public PoliticalParty(String name, String ideology, int numReps, int electionsWon, int electionsLost, double pollingAverage, boolean inCoalition, Leader leader) {
      this.name = name;
      this.ideology = ideology;
      this.numReps = numReps;
      this.electionsWon = electionsWon;
      this.electionsLost = electionsLost;
      this.pollingAverage = pollingAverage;
      this.inCoalition = inCoalition;
      this.leader = leader;
      NumParties++;
      }
      public PoliticalParty(String name, String ideology, double pollingAverage, Leader leader){
      this.name = name;
      this.ideology = ideology;
      this.pollingAverage = pollingAverage;
      this.leader = leader;
      NumParties++;
}

      public String toString() {
    return "Party: " + name + " | Ideology: " + ideology
         + " | Number of Reps: " + numReps + " | Polling Avergae: " + pollingAverage + " | In the Coalition (true/false): " + inCoalition + " | " 
         + leader;
         }
      
      public static int getNumParties(){
         return NumParties;
      }
        
      public void setNumParties(int parties){
      this.NumParties = parties;
      }
      
      public int getNumReps(){
         return numReps;
      }
        
      public void setNumReps(int reps){
      this.numReps = reps;
      }
      
      public String getName(){
         return name;
      }
        
      public void setName(String name){
      this.name = name;
      }
      
      public String getIdeology(){
         return ideology;
      }
        
      public void setIdeology(String ideology){
      this.ideology = ideology;
      }
      
      public int getElectionsWon(){
         return electionsWon;
      }
        
      public void setElectionsWon(int electionsWon){
      this.electionsWon = electionsWon;
      }
      
      public int getElectionsLost(){
         return electionsLost;
      }
        
      public void setElectionsLost(int electionsLost){
      this.electionsLost = electionsLost;
      }
      
      public double getPollingAverage(){
         return pollingAverage;
      }
        
      public void setPollingAverage(double pollingAverage){
      this.pollingAverage = pollingAverage;
      }
    
      public boolean getInCoalition(){
         return inCoalition;
      }
        
      public void setInCoalition(boolean inCoalition){
      this.inCoalition = inCoalition;
      }
      
      public Leader getLeader(){
         return leader;
      }
        
      public void setLeader(Leader leaderA){
      this.leader = leaderA;
      }
      

      
      public static void main(String[] args){
      
      }
      
 
}
  