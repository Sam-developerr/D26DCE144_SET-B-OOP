package kitchen.model;

public class DaySales{

    private int billCount;
    private int total;

    public synchronized int issueBill(int amout){
        billCount++;

        total = total + amount;

        return billCount;
    }

    public synchronized  int getbillCount(){
        return billCount;     
    }

    public synchronized  int getTotal(){
        return total;
    }
}