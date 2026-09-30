package tests;

import main.Arc;
import main.PetriNet;
import main.Place;
import main.Transition;

import java.util.ArrayList;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * A class for the integration tests of PetriNets.
 */
public class IntegrationTests {

    @Test
    void testSimplePetriNet(){

        /*
         * A first very simple net with 2 places, 2 arcs and a transition
         *
         *             Initial net :
         *
         *      3*  --3-->  ||  --3-->  *0
         */

        System.out.println("\nUn premier réseaux : \n");

        PetriNet petrinet = new PetriNet(new ArrayList<Place>(), new ArrayList<Transition>(), new ArrayList<Arc>());

        Place p1 = new Place(3); /* Left */
        Place p2 = new Place(0); /* Right */
        Transition t1 = new Transition(petrinet);
        Arc a1 = new Arc(3, p1, t1); /* Left */
        Arc a2 = new Arc(3, t1, p2); /* Right */

        petrinet.addPlace(p1);
        petrinet.addPlace(p2);
        petrinet.addTransition(t1);
        petrinet.addArc(a1);
        petrinet.addArc(a2);

        System.out.println("Nombre de jetons dans p1 avant tirage : " + p1.getTokens());
        System.out.println("Nombre de jetons dans p2 avant tirage : " + p2.getTokens());

        /*
         * We test if we can fire t1, if it is possible, we fire it
         */

        if (t1.isFirable()){
            System.out.println("La transition t1 est tirable, feu !");
            t1.fire();
        } else {
            System.out.println("La transition t1 n'est pas tirable. Rien ne se passe");
        }

        System.out.println("Nombre de jetons dans p1 après tirage : " + p1.getTokens());
        System.out.println("Nombre de jetons dans p2 après tirage : " + p2.getTokens());

        assertEquals(0, p1.getTokens());
        assertEquals(3, p2.getTokens());
    }

    @Test
    void testComplexPetriNet(){

        /*
         * A more complex petrinet
         *
         *             Initial net :
         *
         *      3*  --2-->      --3-->  *1
         *                  ||
         *      2*  --1-->      --1-->  *0
         */

        System.out.println("\nUn deuxième réseaux : \n");

        PetriNet petrinet2 = new PetriNet(new ArrayList<Place>(), new ArrayList<Transition>(), new ArrayList<Arc>());

        Place p3 = new Place(3); /* Top left */
        Place p4 = new Place(2); /* Bottom left */
        Place p5 = new Place(1); /* Top right */
        Place p6 = new Place (0); /* Bottom right */
        Transition t2 = new Transition(petrinet2);
        Arc a3 = new Arc(2, p3, t2); /* Top left */
        Arc a4 = new Arc(1, p4, t2); /* Bottom left */
        Arc a5 = new Arc(3, t2, p5); /* Top right */
        Arc a6 = new Arc(1, t2, p6); /* Bottom right */

        petrinet2.addPlace(p3);
        petrinet2.addPlace(p4);
        petrinet2.addPlace(p5);
        petrinet2.addPlace(p6);
        petrinet2.addTransition(t2);
        petrinet2.addArc(a3);
        petrinet2.addArc(a4);
        petrinet2.addArc(a5);
        petrinet2.addArc(a6);

        System.out.println("Nombre de jetons dans p3 avant tirage : " + p3.getTokens());
        System.out.println("Nombre de jetons dans p4 avant tirage : " + p4.getTokens());
        System.out.println("Nombre de jetons dans p5 avant tirage : " + p5.getTokens());
        System.out.println("Nombre de jetons dans p6 avant tirage : " + p6.getTokens());

        /*
         * We test if we can fire t1, if it is possible, we fire it
         */

        if (t2.isFirable()){
            System.out.println("La transition t2 est tirable, feu !");
            t2.fire();
        } else {
            System.out.println("La transition t2 n'est pas tirable. Rien ne se passe");
        }

        System.out.println("Nombre de jetons dans p3 après tirage : " + p3.getTokens());
        System.out.println("Nombre de jetons dans p4 après tirage : " + p4.getTokens());
        System.out.println("Nombre de jetons dans p5 après tirage : " + p5.getTokens());
        System.out.println("Nombre de jetons dans p6 après tirage : " + p6.getTokens());

        /*
         * We check that t2 is no longer firable
         */

        if (t2.isFirable()){
            System.out.println("La transition t2 est tirable, feu !");
            t2.fire();
        } else {
            System.out.println("La transition t2 n'est pas tirable. Rien ne se passe");
        }

        assertEquals(1, p3.getTokens());
        assertEquals(1, p4.getTokens());
        assertEquals(4, p5.getTokens());
        assertEquals(1, p6.getTokens());
    }
}
