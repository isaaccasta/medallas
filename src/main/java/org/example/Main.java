package org.example;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner lea = new Scanner(System.in);
        String nom;
        int meda, moda;
        int subM = 0, td;
        System.out.println("digite nombre del depostis");
        nom=lea.next();
        System.out.println("modalidad (1.carrera, 2.subacuatico, 3.clavados, 4.natacion artistica");
        moda=lea.nextInt();
        System.out.println("cantidad medallas");
        meda=lea.nextInt();
        if(moda == 1)
        {
            subM = 300000;
        }
        else{
            if(moda == 2){
                subM = 40000;

            }
            else{
                if(moda ==3){
                    subM = 500000;
                }
                else{
                    if(moda ==4){
                        subM = 1000000;
                    }
                }

            }




        }
        td = subM * meda;


        System.out.println("nombre del jugador:"+ nom);
        System.out.println("canridad de medallas"+meda);
        System.out.println("total de dinero: &"+ td);
    }
}
