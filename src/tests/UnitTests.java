package tests;

import main.PetriNet;
import main.Arc;
import main.Place;
import main.Transition;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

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
        List<Place> places = new ArrayList<>();
        List<Transition> transitions = new ArrayList<>();
        List<Arc> arcs = new ArrayList<>();

        PetriNet petrinet = new PetriNet(places, transitions, arcs);
        Place p1 = new Place(0);
        Place p2 = new Place(0);
        Arc a = new Arc(0, p1, p2);
        petrinet.addArc(a);

        assertEquals(1, petrinet.arcs.size());
        // NOTE : when adding an arc, we should check if the given source and the given destination are part of the petrinet (not implemented yet)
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
        List<Place> places = new ArrayList<>();
        List<Transition> transitions = new ArrayList<>();
        List<Arc> arcs = new ArrayList<>();

        Place p1 = new Place(0);
        Place p2 = new Place(0);
        Arc a = new Arc(0, p1, p2);
        arcs.add(a);
        places.add(p1);
        places.add(p2);
        
        PetriNet petrinet = new PetriNet(places, transitions, arcs);
    }

    @Test
    void testOutgoingArcs(){

    }

    /*
     * Units tests for Arc.java
     */

    @Test
    void testArcConstructor(){

    }

    @Test
    void testChangeWeight(){

    }

    @Test
    void testGetWeight(){

    }

    @Test
    void testGetSource(){

    }

    @Test
    void testGetDestination(){

    }

    @Test
    void testEquals(){

    }

    /*
     * Units tests for Place.java
     */

    @Test
    void testPlaceConstructor(){

    }

    @Test
    void testAddTokens(){

    }

    @Test
    void testRemoveTokens(){

    }

    @Test
    void testGetTokens(){

    }

    /*
     * Units tests for Transition.java
     */

    @Test
    void testTransitionConstructor(){

    }

    @Test
    void testIsFirable(){

    }

    @Test
    void testFire(){

    }
}
