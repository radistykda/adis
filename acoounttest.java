public class acoounttest {
     public static void main(String[] args){
        savingaccount sa0001 = new savingaccount();
        sa0001.balance = 10000;
        sa0001.balance += sa0001.calcInterest();
        sa0001.name = "Radisty";
        sa0001.interestRate = 0.02;

        sa0001.displayCustomer();
        

    }
    public class Bond{}
        public String name;
        public double balance, rate;
        public int term, monthsRemaining;
        public void setTermAndRate(int t){
        if(t>=0 && t<12){
                rate = 0.005;
        }else if(t>=12 && t<24){
                rate = 0.010;
        }else if(t>=24 && t<36){
                rate = 0.015;
        }else if(t>=36 && t<48){
                rate = 0.020;
        }else if(t>=48 && t<=60){
                rate = 0.025;
        }else{
        
                System.out.println("Invalid Term");
                t = 0;
            }
            term = t;
            monthsRemaining = t;
        }
        public void earnInterest(){
            if(monthsRemaining > 0){
                balance += balance * rate / 12;
                monthsRemaining--;
                System.out.println("Balance: $" +balance);
                System.out.println("Rate: " +rate);
                System.out.println("Months Remaining: "
                + monthsRemaining);
            }  
          else{
                System.out.println("Bond Matured");
            
        
            }
        }
    }
