class SM{
    int data;
    boolean f=false;
    public synchronized void put(int data){
        try{
        if(f==true){
            wait();
        
        data=a;
        System.out.println("put "+" " +data);
        f=true;
        notify();
        }
    }
        catch(Expection e){
        }
    }
}

    public synchronized void get(int data){
    try{
        if(f==false){
            wait();
        System.out.println("get "+" " +data);
        f=false;
        notify();
        }
    }
    catch(Expection e){

    }
    
    }

class Producer extends Thread{
    SM s;
    public Producer(SM s){
        this.s=s;
    }
    public void run(){
        int i=1;
        while(true){
            s.put(i);
            i++;
        }
    }

}
class Consumer extends Thread{
    SM s;
    public Consumer(SM s){
        this.s=s;
    }
    public void run(){
        int i=1;
        while(true){
            s.put(i);
            i++;
        }
    }
}
class PCS{
    public static void main(String args[]){
    SM s=new SM();
    Producer p=new Producer(s);
    Consumer c=new Consumer(s);
    p.start();
    c.start();
    }
}