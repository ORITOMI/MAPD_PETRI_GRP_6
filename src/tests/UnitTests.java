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

    /**
     * Assert that the constructor create lists with the required type
     */
    @Test
    void testPetriNetConstructor(){
        List<Place> places = new ArrayList<>();
        List<Transition> transitions = new ArrayList<>();
        List<Arc> arcs = new ArrayList<>();

        PetriNet petrinet = new PetriNet(places, transitions, arcs);

        assertTrue(petrinet.places instanceof List<Place>);
        assertTrue(petrinet.transitions instanceof List<Transition>);
        assertTrue(petrinet.arcs instanceof List<Arc>);
    }

    /**
     * Assert that we add a place to a petrinet with the given petrinet
     */
    @Test
    void testAddPlace(){
        List<Place> places = new ArrayList<>();
        List<Transition> transitions = new ArrayList<>();
        List<Arc> arcs = new ArrayList<>();

        PetriNet petrinet = new PetriNet(places, transitions, arcs);
        Place p = new Place(0);
        petrinet.addPlace(p);

        assertEquals(1, petrinet.places.size());
    }

    /**
     * Assert if we can delete a place from a petrinet
     */
    @Test
    void testDeletePlace(){
        List<Place> places = new ArrayList<>();
        List<Transition> transitions = new ArrayList<>();
        List<Arc> arcs = new ArrayList<>();

        Place p = new Place(0);
        places.add(p);
        PetriNet petrinet = new PetriNet(places, transitions, arcs);

        petrinet.deletePlace(p);

        assertEquals(0, petrinet.places.size());
    }

    /**
     * Assert if we can add a transition to a petrinet
     */
    @Test
    void testAddTransition(){
        List<Place> places = new ArrayList<>();
        List<Transition> transitions = new ArrayList<>();
        List<Arc> arcs = new ArrayList<>();

        PetriNet petrinet = new PetriNet(places, transitions, arcs);
        Transition t = new Transition(petrinet);
        petrinet.addTransition(t);

        assertEquals(1, petrinet.transitions.size());
    }

    /**
     * Assert if we can delete a transition from a petrinet !!! We assume that addTransition is working !!!
     */
    @Test
    void testDeleteTransition(){
        List<Place> places = new ArrayList<>();
        List<Transition> transitions = new ArrayList<>();
        List<Arc> arcs = new ArrayList<>();

        PetriNet petrinet = new PetriNet(places, transitions, arcs);
        Transition t = new Transition(petrinet);
        petrinet.addTransition(t);

        petrinet.deleteTransition(t);

        assertEquals(0, petrinet.transitions.size());
    }

    /**
     * Assert that we add a arc to a petrinet
     */
    //TODO: when adding an arc, we should check if the given source and the given destination are part of the petrinet (not implemented yet)
    @Test
    void testAddArc(){
        List<Place> places = new ArrayList<>();
        List<Transition> transitions = new ArrayList<>();
        List<Arc> arcs = new ArrayList<>();

        PetriNet petrinet = new PetriNet(places, transitions, arcs);
        Place p1 = new Place(0);
        Transition t = new Transition(petrinet);
        Arc a = new Arc(0, p1, t);
        petrinet.addPlace(p1);
        petrinet.addTransition(t);
        petrinet.addArc(a);

        assertEquals(1, petrinet.arcs.size());
    }

    /**
     * Assert if we can delete an arc from a petrinet
     */
    @Test
    void testDeleteArc(){
        List<Place> places = new ArrayList<>();
        List<Transition> transitions = new ArrayList<>();
        List<Arc> arcs = new ArrayList<>();

        Place p1 = new Place(0);
        PetriNet petrinet = new PetriNet(places, transitions, arcs);
        Transition t = new Transition(petrinet);
        Arc a = new Arc(0, p1, t);
        arcs.add(a);

        petrinet.deleteArc(a);

        assertEquals(0, petrinet.arcs.size());
    }

    /**
     * Assert if we can get all the arcs going in a given place from a petrinet
     * For the test, we create a simple petrinet with a place going in a transition
     */
    @Test
    void testGetIncomingArcs(){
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

    /**
     * Assert if we can get all the arcs going in a given place from a petrinet
     * For the test, we create a simple petrinet with a transition going in a place
     */
    @Test
    void testOutgoingArcs(){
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

    /**
     * Assert that the constructor create lists with the required type
     */
    @Test
    void testArcConstructor(){
        PetriNet p = new PetriNet(new ArrayList<>(),new ArrayList<>(),new ArrayList<>());
        int w = 0;
        Place s = new Place(0);
        p.addPlace(s);
        Transition d = new Transition(p);
        p.addTransition(d);


        Arc a = new Arc(w, s, d);
        p.addArc(a);

        assertTrue(a instanceof Arc);
    }

    /**
     * Assert that we can get the weight of a given arc in a petrinet
     */
    @Test
    void testGetWeight(){
        int w = 4;
        PetriNet p = new PetriNet(new ArrayList<>(),new ArrayList<>(),new ArrayList<>());
        Place s = new Place(0);
        p.addPlace(s);
        Transition d = new Transition(p);
        p.addTransition(d);

        Arc a = new Arc(w, s, d);
        p.addArc(a);

        assertEquals(4, a.getWeight());
    }

    /**
     * Assert that we can change the weight of a given arc in a petrinet
     * We assume that getWeight is working !!
     */
    @Test
    void testChangeWeight(){
        int w = 0;
        PetriNet p = new PetriNet(new ArrayList<>(),new ArrayList<>(),new ArrayList<>());
        Place s = new Place(0);
        p.addPlace(s);
        Transition d = new Transition(p);
        p.addTransition(d);

        Arc a = new Arc(w, s, d);

        a.changeWeight(3);

        assertEquals(3, a.getWeight());
    }

    /**
     * Assert if we can find the source of an arc in a petrinet
     * For the test, we create a simple petrinet with a transition going in a place
     */
    @Test
    void testGetSource(){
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

    /**
     * Assert if we can find the destination of an arc in a petrinet
     * For the test, we create a simple petrinet with a transition going in a place
     */
    @Test
    void testGetDestination(){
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

    /**
     * Assert if the equals methods for arcs is working
     */
    @Test
    void testEquals(){
        int w = 0;
        PetriNet p = new PetriNet(new ArrayList<>(),new ArrayList<>(),new ArrayList<>());
        Place s = new Place(0);
        p.addPlace(s);
        Transition d = new Transition(p);
        p.addTransition(d);

        Arc a = new Arc(w, s, d);

        assertTrue(a.equals(a));
    }

    /**
     * Assert if a regular arc is active
     * For the test, we create a simple petrinet with a place going in a transition
     */
    @Test
    void testIsActive(){
        List<Place> places = new ArrayList<>();
        List<Transition> transitions = new ArrayList<>();
        List<Arc> arcs = new ArrayList<>();

        PetriNet petrinet = new PetriNet(places, transitions, arcs);
        Place p1 = new Place(2);
        Transition t = new Transition(petrinet);
        petrinet.addPlace(p1);
        petrinet.addTransition(t);
        Arc a = new Arc(2, p1, t);
        petrinet.addArc(a);

        assertTrue(petrinet.arcs.getFirst().isActive());
    }

    /**
     * Assert if we can consume the tokens of a place linked to a regular arc
     * For the test, we create a simple petrinet with a place going in a transition
     */
    @Test
    void testConsume(){
        List<Place> places = new ArrayList<>();
        List<Transition> transitions = new ArrayList<>();
        List<Arc> arcs = new ArrayList<>();

        PetriNet petrinet = new PetriNet(places, transitions, arcs);
        Place p1 = new Place(3);
        Transition t = new Transition(petrinet);
        petrinet.addPlace(p1);
        petrinet.addTransition(t);
        Arc a = new Arc(2, p1, t);
        petrinet.addArc(a);

        petrinet.arcs.getFirst().consume();

        assertEquals(1, petrinet.places.getFirst().getTokens());
    }

    /*
     * Units tests for Place.java
     */

    /**
     * Assert that the constructor create lists with the required type
     */
    @Test
    void testPlaceConstructor(){
        int t = 0;

        Place p = new Place(t);

        assertTrue(p instanceof Place);
    }

    /**
     * Assert that we can get tokens to an existing place in a petrinet
     */
    @Test
    void testGetTokens(){
        int t = 1;

        Place p = new Place(t);

        assertEquals(1, p.getTokens());
    }

    /**
     * Assert that we can add tokens to an existing place in a petrinet
     * WE ASSUME THAT GETTOKENS WORKS
     */
    //TODO: We musn't be able to remove tokens to an empty place (not implemented yet)
    @Test
    void testRemoveTokens(){
        int t = 1;

        Place p = new Place(t);
        p.removeTokens(1);

        assertEquals(0, p.getTokens());
    }

    /**
     * Assert that we can add tokens to an existing place in a petrinet
     * WE ASSUME THAT GETTOKENS WORKS
     */
    @Test
    void testAddTokens(){
        int t = 0;

        Place p = new Place(t);
        p.addTokens(1);

        assertEquals(1, p.getTokens());
    }

    /**
     * Assert that we can set tokens to an existing place in a petrinet
     * WE ASSUME THAT GETTOKENS WORKS
     */
    @Test
    void testSetTokens(){
        int t = 0;

        Place p = new Place(t);
        p.setTokens(1);

        assertEquals(1, p.getTokens());
    }

    /*
     * Units tests for Transition.java
     */

    /**
     * Assert if we can build a transition in a given petrinet
     */
    @Test
    void testTransitionConstructor(){
        List<Place> places = new ArrayList<>();
        List<Transition> transitions = new ArrayList<>();
        List<Arc> arcs = new ArrayList<>();

        PetriNet petrinet = new PetriNet(places, transitions, arcs);
        Transition t = new Transition(petrinet);

        assertTrue(t instanceof Transition);
    }

    /**
     * Assert if a transition is firable
     * For the test, we create a simple petrinet with a transition going in a place
     */
    @Test
    void testIsFirable(){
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

    /**
     * Assert if we can fire a transition correctly
     * This test is handled in Integration tests.
     */
    @Test
    void testFire(){
        assertTrue(true);
    }

    /*
     * Units tests for ZeroArc.java
     */

    /**
     * Assert if a zero arc is active
     * For the test, we create a simple petrinet with a place going in a transition
     */
    @Test
    void testZeroArcIsActive(){
        List<Place> places = new ArrayList<>();
        List<Transition> transitions = new ArrayList<>();
        List<Arc> arcs = new ArrayList<>();

        PetriNet petrinet = new PetriNet(places, transitions, arcs);
        Place p1 = new Place(0);
        Transition t = new Transition(petrinet);
        petrinet.addPlace(p1);
        petrinet.addTransition(t);
        ZeroArc a = new ZeroArc(2, p1, t);
        petrinet.addArc(a);

        assertTrue(petrinet.arcs.getFirst().isActive());
    }

    /**
     * Assert if we can consume the tokens of a place linked to a zero arc
     * For the test, we create a simple petrinet with a place going in a transition
     */
    @Test
    void testZeroArcConsume(){
        List<Place> places = new ArrayList<>();
        List<Transition> transitions = new ArrayList<>();
        List<Arc> arcs = new ArrayList<>();

        PetriNet petrinet = new PetriNet(places, transitions, arcs);
        Place p1 = new Place(0);
        Transition t = new Transition(petrinet);
        petrinet.addPlace(p1);
        petrinet.addTransition(t);
        ZeroArc a = new ZeroArc(2, p1, t);
        petrinet.addArc(a);

        petrinet.arcs.getFirst().consume();

        assertEquals(0, petrinet.places.getFirst().getTokens());
    }

    /*
     * Units tests for EmptyingArc.java
     */

    /**
     * Assert if an emptying arc is active
     * For the test, we create a simple petrinet with a place going in a transition
     */
    @Test
    void testEmptyingArcIsActive(){
        List<Place> places = new ArrayList<>();
        List<Transition> transitions = new ArrayList<>();
        List<Arc> arcs = new ArrayList<>();

        PetriNet petrinet = new PetriNet(places, transitions, arcs);
        Place p1 = new Place(1);
        Transition t = new Transition(petrinet);
        petrinet.addPlace(p1);
        petrinet.addTransition(t);
        EmptyingArc a = new EmptyingArc(2, p1, t);
        petrinet.addArc(a);

        assertTrue(petrinet.arcs.getFirst().isActive());
    }

    /**
     * Assert if we can consume the tokens of a place linked to an emptying arc
     * For the test, we create a simple petrinet with a place going in a transition
     */
    @Test
    void testEmptyingArcConsume(){
        List<Place> places = new ArrayList<>();
        List<Transition> transitions = new ArrayList<>();
        List<Arc> arcs = new ArrayList<>();

        PetriNet petrinet = new PetriNet(places, transitions, arcs);
        Place p1 = new Place(3);
        Transition t = new Transition(petrinet);
        petrinet.addPlace(p1);
        petrinet.addTransition(t);
        EmptyingArc a = new EmptyingArc(12, p1, t);
        petrinet.addArc(a);

        petrinet.arcs.getFirst().consume();

        assertEquals(0, petrinet.places.getFirst().getTokens());
    }
}
