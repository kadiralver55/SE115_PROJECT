import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    static final int MONTHS = 12;
    static final int DAYS = 28;
    static final int COMMS = 5;
    static String[] commodities = {"Gold", "Oil", "Silver", "Wheat", "Copper"};
    static String[] months = {"January","February","March","April","May","June",
            "July","August","September","October","November","December"};

    static int[][][] data = new int[MONTHS][DAYS][COMMS];

    // ======== REQUIRED METHOD LOAD DATA (Students fill this) ========
    public static void loadData(){
        String loadedData="Data_Files/";
        for(int i=0;i<MONTHS;i++){
            String file =loadedData+months[i]+".txt";
            try{
                Scanner reader=new Scanner(new File(file));
                reader.nextLine();
                while(reader.hasNextLine()){
                    String line =reader.nextLine();
                    if(line.trim().isEmpty())
                        continue;
                    String[] part=line.split(",");
                    if(part.length != 3)
                        continue;
                    int day=Integer.parseInt(part[0].trim())-1;
                    String commodity=part[1].trim();
                    int profit=Integer.parseInt(part[2].trim());
                    int commIndex=-1;
                    for(int j=0;j<COMMS;j++){
                        if(commodities[j].equals(commodity)){
                            commIndex=j;
                            break;
                        }
                    }
                    if(commIndex !=-1 && day>=0 && day<DAYS) {
                        data[i][day][commIndex]=profit;
                    }
                }
                reader.close();
            } catch(IOException e) {
                System.out.println("Error reading file: " + file);
            }
        }
    }

    // ======== 10 REQUIRED METHODS (Students fill these) ========

    public static String mostProfitableCommodityInMonth(int month){
        if(month<0||month>=MONTHS)return "INVALID_MONTH";
        String bestComm=" ";
        int maxProf= Integer.MIN_VALUE;

        for(int i=0; i<COMMS;i++){
            int total=0;
            for(int j=0;j<DAYS;j++){
                total+= data[month][j][i];
            }
            if(total>maxProf){
                maxProf=total;
                bestComm=commodities[i];
            }
        }
        return bestComm+" "+maxProf;
    }
    public static int totalProfitOnDay(int month,int day){
        if(month<0||month>=MONTHS||day<1||day>DAYS) return -99999;
        int totalDaily= 0;
        for(int i=0;i<COMMS;i++){
            totalDaily+= data[month][day-1][i];
        }
        return totalDaily;
    }
    public static int commodityProfitInRange(String commodity,int from,int to){
        int cIndex=-1;
        for(int i=0;i<COMMS;i++){
            if(commodities[i].equals(commodity))cIndex=i;
        }
        if(cIndex==-1||from<1||to>28||from>to)return -99999;

        int totalProf=0;
        for(int i=0;i<MONTHS;i++){
            for(int j=from;j<=to;j++){
                totalProf+=data[i][j-1][cIndex];
            }
        }
        return totalProf;
    }
    public static int bestDayOfMonth(int month){
        if(month<0 || month>=MONTHS)return -1;
        int maxProf=Integer.MIN_VALUE;
        int bestDay=-1;

        for(int i=0;i<DAYS;i++){
            int totalDaily=0;
            for(int j=0;j<COMMS;j++){
                totalDaily+=data[month][i][j];
            }
            if(totalDaily>maxProf){
                maxProf=totalDaily;
                bestDay=i+1;
            }
        }
        return bestDay;
    }
    public static String bestMonthForCommodity(String comm){
        int cIndex=-1;
        for(int i=0;i<COMMS;i++){
            if(commodities[i].equals(comm))cIndex=i;
        }
        if(cIndex==-1)return "INVALID_COMMODITY";
        int maxProf=Integer.MIN_VALUE;
        int bestMonthInd=-1;
        for(int i=0;i<MONTHS; i++){
            int totalMonthly=0;
            for(int j=0;j<DAYS;j++){
                totalMonthly += data[i][j][cIndex];
            }
            if(totalMonthly>maxProf){
                maxProf=totalMonthly;
                bestMonthInd=i;
            }
        }
        return months[bestMonthInd];
    }
    public static int consecutiveLossDays(String comm){
        int cIndex=-1;
        for(int i=0;i<COMMS;i++){
            if(commodities[i].equals(comm))cIndex=i;
        }
        if(cIndex==-1)return -1;

        int maxStreak=0;
        int currentStreak=0;
        for(int i=0;i<MONTHS;i++){
            for(int j=0;j<DAYS;j++){
                if(data[i][j][cIndex]<0){
                    currentStreak++;
                } else{
                    if(currentStreak>maxStreak){
                        maxStreak=currentStreak;
                    }
                    currentStreak = 0;
                }
            }
        }
        if(currentStreak>maxStreak){
            maxStreak=currentStreak;
        }
        return maxStreak;
    }
    public static int daysAboveThreshold(String comm, int threshold){
        int cIndex= -1;
        for(int i=0;i<COMMS;i++) {
            if(commodities[i].equals(comm)) cIndex=i;
        }
        if(cIndex==-1) return -1;

        int count=0;
        for(int i=0;i<MONTHS;i++){
            for(int j=0;j<DAYS;j++){
                if(data[i][j][cIndex]>threshold){
                    count++;
                }
            }
        }
        return count;
    }
    public static int biggestDailySwing(int month){
        if(month<0||month>=MONTHS) return -99999;
        int maxSwing= 0;
        for(int i=0;i<DAYS-1;i++){
            int totalToday = 0;
            int totalTomorrow = 0;

            for(int j=0;j<COMMS;j++){
                totalToday+= data[month][i][j];
                totalTomorrow+= data[month][i+1][j];
            }
            int swing=Math.abs(totalToday-totalTomorrow);
            if(swing>maxSwing){
                maxSwing=swing;
            }
        }
        return maxSwing;
    }
    public static String compareTwoCommodities(String com1,String com2){
        int indcom1=-1;
        int indcom2=-1;
        for(int i=0;i<COMMS;i++){
            if(commodities[i].equals(com1)) indcom1= i;
            if(commodities[i].equals(com2)) indcom2= i;
        }
        if(indcom1==-1||indcom2==-1) return "INVALID_COMMODITY";
        int total1=0;
        int total2=0;
        for(int i=0;i<MONTHS;i++){
            for(int j=0;j<DAYS;j++){
                total1+=data[i][j][indcom1];
                total2+=data[i][j][indcom2];
            }
        }
        if(total1>total2){
            return com1+" is better by "+(total1-total2);
        } else if(total2>total1){
            return com2+" is better by "+(total2-total1);
        } else{
            return "Equal";
        }
    }
    public static String bestWeekOfMonth(int month){
        if(month<0||month>=MONTHS)return "INVALID_MONTH";
        int[] weekProf=new int[4];
        for(int i=0;i<DAYS;i++){
            int weekIndex= i/7;
            for(int j= 0;j<COMMS;j++){
                weekProf[weekIndex]+= data[month][i][j];
            }
        }
        int maxP= weekProf[0];
        int bestW=1;
        for(int i=1;i<4;i++){
            if(weekProf[i]>maxP){
                maxP= weekProf[i];
                bestW=i+1;
            }
        }
        return "Week "+bestW;
    }

    public static void main(String[] args)throws FileNotFoundException{
        loadData();
        System.out.println("Data loaded – ready for queries");
    }
}