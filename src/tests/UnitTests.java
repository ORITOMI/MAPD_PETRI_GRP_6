package tests;

import main.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TransferQueue;

import static org.junit.jupiter.api.Assertions.*;


/**
 * A class for the unit tests of PetriNets.
 */
public class UnitTests {

    /*
     * Units tests for PetriNet.java
     */

    @Test
    void testPetriNetConstructor(){
        // Assert that the constructor create lists with the required type
        List<Place> places = new ArrayList<>();
        List<Transition> transitions = new ArrayList<>();
        List<Arc> arcs = new ArrayList<>();

        PetriNet petrinet = new PetriNet(places, transitions, arcs);

        assertTrue(petrinet.places instanceof List<Place>);
        assertTrue(petrinet.transitions instanceof List<Transition>);
        assertTrue(petrinet.arcs instanceof List<Arc>);
    }

    @Test
    void testAddPlace(){
        // Assert that we add a place to a petrinet with the given
        List<Place> places = new ArrayList<>();
        List<Transition> transitions = new ArrayList<>();
        List<Arc> arcs = new ArrayList<>();

        PetriNet petrinet = new PetriNet(places, transitions, arcs);
        Place p = new Place(0);
        petrinet.addPlace(p);

        assertEquals(1, petrinet.places.size());
    }

    @Test
    void testDeletePlace(){
        // Assert if we can delete a place from a petrinet
        List<Place> places = new ArrayList<>();
        List<Transition> transitions = new ArrayList<>();
        List<Arc> arcs = new ArrayList<>();

        Place p = new Place(0);
        places.add(p);
        PetriNet petrinet = new PetriNet(places, transitions, arcs);

        petrinet.deletePlace(p);

        assertEquals(0, petrinet.places.size());
    }

    @Test
    void testAddTransition(){
        // Assert if we can add a transition to a petrinet
        List<Place> places = new ArrayList<>();
        List<Transition> transitions = new ArrayList<>();
        List<Arc> arcs = new ArrayList<>();

        PetriNet petrinet = new PetriNet(places, transitions, arcs);
        Transition t = new Transition(petrinet);
        petrinet.addTransition(t);

        assertEquals(1, petrinet.transitions.size());
    }

    @Test
    void testDeleteTransition(){
        // Assert if we can delete a transition from a petrinet !!! We assume that addTransition is working !!!
        List<Place> places = new ArrayList<>();
        List<Transition> transitions = new ArrayList<>();
        List<Arc> arcs = new ArrayList<>();

        PetriNet petrinet = new PetriNet(places, transitions, arcs);
        Transition t = new Transition(petrinet);
        petrinet.addTransition(t);

        petrinet.deleteTransition(t);

        assertEquals(0, petrinet.transitions.size());
    }

    @Test
    void testAddArc(){
        // Assert that we add a arc to a petrinet
        //TODO: when adding an arc, we should check if the given source and the given destination are part of the petrinet (not implemented yet)
        List<Place> places = new ArrayList<>();
        List<Transition> transitions = new ArrayList<>();
        List<Arc> arcs = new ArrayList<>();

        PetriNet petrinet = new PetriNet(places, transitions, arcs);
        Place p1 = new Place(0);
        Place p2 = new Place(0);
        Arc a = new Arc(0, p1, p2);
        petrinet.addArc(a);

        assertEquals(1, petrinet.arcs.size());
    }

    @Test
    void testDeleteArc(){
        // Assert if we can delete an arc from a petrinet
        List<Place> places = new ArrayList<>();
        List<Transition> transitions = new ArrayList<>();
        List<Arc> arcs = new ArrayList<>();

        Place p1 = new Place(0);
        Place p2 = new Place(0);
        Arc a = new Arc(0, p1, p2);
        arcs.add(a);
        PetriNet petrinet = new PetriNet(places, transitions, arcs);

        petrinet.deleteArc(a);

        assertEquals(0, petrinet.arcs.size());
    }

    @Test
    void testGetIncomingArcs(){
        // Assert if we can get all the arcs going in a given place from a petrinet
        // For the test, we create a simple petrinet with a place going in a transition
        List<Place> places = new ArrayList<>();
        List<Transition> transitions = new ArrayList<>();
        List<Arc> arcs = new ArrayList<>();

        PetriNet petrinet = new PetriNet(places, transitions, arcs);
        Place p1 = new Place(0);
        Transition t = new Transition(petrinet);
        petrinet.addPlace(p1);
        petrinet.addTransition(t);
        Arc a = new Arc(0, p1, t);
        petrinet.addArc(a);

        assertEquals(a, petrinet.getIncomingArcs(t).getFirst());
    }

    @Test
    void testOutgoingArcs(){
        // Assert if we can get all the arcs going in a given place from a petrinet
        // For the test, we create a simple petrinet with a transition going in a place
        List<Place> places = new ArrayList<>();
        List<Transition> transitions = new ArrayList<>();
        List<Arc> arcs = new ArrayList<>();

        PetriNet petrinet = new PetriNet(places, transitions, arcs);
        Place p1 = new Place(0);
        Transition t = new Transition(petrinet);
        petrinet.addPlace(p1);
        petrinet.addTransition(t);
        Arc a = new Arc(0, t, p1);
        petrinet.addArc(a);

        assertEquals(a, petrinet.getOutgoingArcs(t).getFirst());
    }

    /*
     * Units tests for Arc.java
     */

    @Test
    void testArcConstructor(){
        // Assert that the constructor create lists with the required type
        //TODO: we must check that we cant connect two places or two transition (not implemented yet)
        int w = 0;
        Node s = new Place(0);
        Node d = new Place(0);

        Arc a = new Arc(w, s, d);

        assertTrue(a instanceof Arc);
    }

    @Test
    void testGetWeight(){
        // Assert that we can get the weight of a given arc in a petrinet
        int w = 4;
        Node s = new Place(0);
        Node d = new Place(0);

        Arc a = new Arc(w, s, d);

        assertEquals(4, a.getWeight());
    }

    @Test
    void testChangeWeight(){
        // Assert that we can change the weight of a given arc in a petrinet
        // We assume that getWeight is working !!
        int w = 0;
        Node s = new Place(0);
        Node d = new Place(0);

        Arc a = new Arc(w, s, d);

        a.changeWeight(3);

        assertEquals(3, a.getWeight());
    }

    @Test
    void testGetSource(){
        // Assert if we can find the source of an arc in a petrinet
        // For the test, we create a simple petrinet with a transition going in a place
        List<Place> places = new ArrayList<>();
        List<Transition> transitions = new ArrayList<>();
        List<Arc> arcs = new ArrayList<>();

        PetriNet petrinet = new PetriNet(places, transitions, arcs);
        Place p1 = new Place(0);
        Transition t = new Transition(petrinet);
        petrinet.addPlace(p1);
        petrinet.addTransition(t);
        Arc a = new Arc(0, t, p1);
        petrinet.addArc(a);

        assertEquals(t, petrinet.arcs.getFirst().getSource());
    }

    @Test
    void testGetDestination(){
        // Assert if we can find the destination of an arc in a petrinet
        // For the test, we create a simple petrinet with a transition going in a place
        List<Place> places = new ArrayList<>();
        List<Transition> transitions = new ArrayList<>();
        List<Arc> arcs = new ArrayList<>();

        PetriNet petrinet = new PetriNet(places, transitions, arcs);
        Place p1 = new Place(0);
        Transition t = new Transition(petrinet);
        petrinet.addPlace(p1);
        petrinet.addTransition(t);
        Arc a = new Arc(0, t, p1);
        petrinet.addArc(a);

        assertEquals(p1, petrinet.arcs.getFirst().getDestination());
    }

    @Test
    void testEquals(){
        // Assert if the equals methods for arcs is working
        Place p1 = new Place(0);
        Place p2 = new Place(0);

        Arc a1 = new Arc(0, p1, p2);

        assertTrue(a1.equals(a1));
    }

    /*
     * Units tests for Place.java
     */

    @Test
    void testPlaceConstructor(){
        // Assert that the constructor create lists with the required type
        //TODO: we must check that we cant connect two places or two transition (not implemented yet)
        int t = 0;

        Place p = new Place(t);

        assertTrue(p instanceof Place);
    }

    @Test
    void testGetTokens(){
        // Assert that we can get tokens to an existing place in a petrinet
        int t = 1;

        Place p = new Place(t);

        assertEquals(1, p.getTokens());
    }

    @Test
    void testRemoveTokens(){
        // Assert that we can add tokens to an existing place in a petrinet
        // WE ASSUME THAT GETTOKENS WORKS
        //TODO: We musn't be able to remove tokens to an empty place (not implemented yet)
        int t = 1;

        Place p = new Place(t);
        p.removeTokens(1);

        assertEquals(0, p.getTokens());
    }

    @Test
    void testAddTokens(){
        // Assert that we can add tokens to an existing place in a petrinet
        // WE ASSUME THAT GETTOKENS WORKS
        int t = 0;

        Place p = new Place(t);
        p.addTokens(1);

        assertEquals(1, p.getTokens());
    }

    /*
     * Units tests for Transition.java
     */

    @Test
    void testTransitionConstructor(){
        // Assert if we can build a transition in a given petrinet
        List<Place> places = new ArrayList<>();
        List<Transition> transitions = new ArrayList<>();
        List<Arc> arcs = new ArrayList<>();

        PetriNet petrinet = new PetriNet(places, transitions, arcs);
        Transition t = new Transition(petrinet);

        assertTrue(t instanceof Transition);
    }

    @Test
    void testIsFirable(){
        // Assert if a transition is firable
        // For the test, we create a simple petrinet with a transition going in a place
        List<Place> places = new ArrayList<>();
        List<Transition> transitions = new ArrayList<>();
        List<Arc> arcs = new ArrayList<>();

        PetriNet petrinet = new PetriNet(places, transitions, arcs);
        Place p1 = new Place(1);
        Transition t = new Transition(petrinet);

        petrinet.addPlace(p1);
        petrinet.addTransition(t);
        Arc a = new Arc(1, t, p1);
        petrinet.addArc(a);

        assertTrue(petrinet.transitions.getFirst().isFirable());
    }

    @Test
    void testFire(){
        // Assert if we can fire a transition correctly
        // This test is handled in Integration tests.
        assertTrue(true);
    }
}
