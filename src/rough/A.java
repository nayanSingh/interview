package rough;


    class B1{  
    B1 get(){return this;}  
    }  
      
    class A extends B1{  
    A get(){return this;}  
    void message(){System.out.println("welcome to covariant return type");}  
      
    public static void main(String args[]){  
    new A().get().message();  
    }  
    }  


