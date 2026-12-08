package ar.edu.utn.frc.tup.piii;

import java.util.Scanner;
import java.util.Stack;

/**
 * Hello Stack!
 *
 */
public class App 
{

    /**
     * This is the main program
     * 
     */
    public static void main( String[] args ) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. */
        Scanner scanner = new Scanner(System.in);

        while(scanner.hasNextLine()) {
            String entrada = scanner.nextLine();
            Stack<Character> pila = new Stack<>();
            boolean bandera = true;
            for(char parteInferior : entrada.toCharArray()){
                if (parteInferior == '[' || parteInferior == '{' || parteInferior == '(')
                {
                    pila.push(parteInferior);
                }
                else if (parteInferior == ']' || parteInferior == '}' || parteInferior == ')'){
                    if(pila.isEmpty()){
                        bandera = false;
                        break;
                    }
                    char parteSuperior = pila.peek();
                    if((parteInferior == '}' && parteSuperior == '{')
                    || (parteInferior == ']' && parteSuperior== '[')
                    || parteInferior == ')' && parteSuperior == '(')
                    {
                        pila.pop();
                    }
                    else {bandera = false;
                    break;}

                }
            }
            if(!pila.isEmpty()){
                bandera = false;
            }
            System.out.println(bandera ? "true" : "false");
        }
    }
}
