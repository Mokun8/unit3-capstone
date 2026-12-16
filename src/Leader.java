public class Leader {

   private String leaderName;
   private String leaderPosition;
   private int yearsAsLeader;
   
   public Leader(){
   leaderName = "Mr. Krokower";
   leaderPosition = "Minister of Education";
   yearsAsLeader = 6;
   }
   public Leader (String name, String position, int years){
     this.leaderName = name;
     this.leaderPosition = position;
     this.yearsAsLeader = years;
     }
     public Leader (String name){
     this.leaderName = name;
     }
     
     public String getLeaderName(){
        return leaderName;
     }
     public String getLeaderPosition(){
        return leaderPosition;
     }
     public int getYearsAsLeader(){
        return yearsAsLeader;
     }
     public String toString() {
     return "Leader Name/Position: " + leaderName + ",  " + leaderPosition;
     }

     public static void main(String[] args){
     
     }



}