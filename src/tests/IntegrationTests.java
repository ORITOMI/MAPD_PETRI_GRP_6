package tests;

import main.*;

import java.util.ArrayList;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * A class for the integration tests of PetriNets.
 */
public class IntegrationTests {

    /**
     * A first very simple net with 2 places, 2 regulars arcs and a transition
     *                       Initial net :
     *               3*  --3-->  ||  --3-->  *0
     */
    @Test
    void testSimplePetriNet(){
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

    /**
     *  A more complex petrinet (still with regular arcs)
     *                       Initial net :
     *                3*  --2-->      --3-->  *1
     *                            ||
     *                2*  --1-->      --1-->  *0
     */
    @Test
    void testComplexPetriNet(){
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

    /**
     * A very more complex petrinet, with two transition, zeroArcs and emptyingArcs
     *              initial net :
     *       p1(3) --EmptyingArc-->   t1                       t2  --1-->  p4(0)
     *                                ||  --2--> p3(1) --2-->  ||
     *       p2(0) ---ZeroArc----->                                --2-->  p5(2)
     */
    @Test
    void testVeryComplexPetriNet(){
        // Building the petrinet
        PetriNet petrinet3 = new PetriNet(new ArrayList<Place>(), new ArrayList<Transition>(), new ArrayList<Arc>());

        Place p1 = new Place(3);
        Place p2 = new Place(0);
        Place p3 = new Place(1);
        Place p4 = new Place(0);
        Place p5 = new Place(2);

        Transition t1 = new Transition(petrinet3);
        Transition t2 = new Transition(petrinet3);

        ZeroArc a1 = new ZeroArc(0, p2, t1);
        EmptyingArc a2 = new EmptyingArc(0, p1, t1);
        Arc a3 = new Arc(2, t1, p3);
        Arc a4 = new Arc(2, p3, t2);
        Arc a5 = new Arc(1, t2, p4);
        Arc a6 = new Arc(2, t2, p5);

        petrinet3.addPlace(p1);
        petrinet3.addPlace(p2);
        petrinet3.addPlace(p3);
        petrinet3.addPlace(p4);
        petrinet3.addPlace(p5);
        petrinet3.addTransition(t1);
        petrinet3.addTransition(t2);
        petrinet3.addArc(a1);
        petrinet3.addArc(a2);
        petrinet3.addArc(a3);
        petrinet3.addArc(a4);
        petrinet3.addArc(a5);
        petrinet3.addArc(a6);

        // First we try to fire t2, which is not firable in the initial state
        assertTrue(!t2.isFirable());

        // Then we check if t1 is firable, which is the case
        assertTrue(t1.isFirable());

        // We fire t1 and check if the closest places are getting the expected tokens
        t1.fire();

        assertEquals(0, p1.getTokens());
        assertEquals(0, p2.getTokens());
        assertEquals(3, p3.getTokens());

        // Now t2 must be firable, so we fire it and look at the tokens
        assertTrue(t2.isFirable());
        t2.fire();

        assertEquals(1, p3.getTokens());
        assertEquals(1, p4.getTokens());
        assertEquals(4, p5.getTokens());

        // Finally, t1 is supposed to not be firable anymore
        assertTrue(!t1.isFirable());
    }
}
