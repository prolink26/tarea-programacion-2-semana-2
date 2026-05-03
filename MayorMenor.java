public  class MayorMenor{
    
    
    private int numero1;
private int numero2;
private int numero3; 
private int numero4;
private int numero5;
    

public MayorMenor(int numero1, int  numero2, int  numero3, int numero4,int numero5){
this.numero1 =  numero1;
this.numero2 =  numero2;
this.numero3 = numero3;
this.numero4 = numero4;
this.numero5 = numero5;

}  
    
    
public MayorMenor(){}

    public void setNumero1(int numero1) {
        this.numero1 = numero1;
    }
    public int getNumero1(int numero1){
        return this.numero1;
    }

    public void setNumero2(int numero2){
        this.numero2 = numero2;
    }
     public int getNumero2(int numero2){
     return this.numero2;
   }
   public void setNumero3(int numero3){
    this.numero3 = numero3;
   }
   public int getNumero4(int Numero3){
    return this.numero3;
   }
   public void setNumero4(int numero4){
    this.numero4 = numero4;
   }
   public int getNumero(int numero4){
    return numero4;
   }
   public void setNumero5(int numero5){
    this.numero5 = numero5;
   }
   public int getNumero5(int numero5){
    this.numero5 = numero5;
        return 0;
   }
    public void MayorYMenor(){
    int Mayor = numero1;
    int Menor = numero1;

      if(numero2 > Mayor) Mayor = numero2;
      if( numero3 > Mayor) Mayor = numero3;
      if(numero4 > Mayor) Mayor = numero4;
      if(numero5 > Mayor) Mayor = numero5;

      if(numero2 < Menor) Menor = numero2;
      if(numero3 < Menor) Menor = numero3;
      if(numero4 < Menor) Menor = numero4;
      if(numero5 < Menor) Menor = numero5;
      System.out.println("el numero mayor es" + Mayor);
      System.out.println("el numero menor es" + Menor);
    }
     
    
    }
 



