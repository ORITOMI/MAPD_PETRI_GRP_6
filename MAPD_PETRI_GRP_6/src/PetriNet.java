import java.util.ArrayList;
import java.util.List;

public class PetriNet {

    //TODO : Change class diagram with the definition used in this code
    //TODO : Implements error handling with messages and think about all the use cases

    public List<Place> places;
    public List<Transition> transitions;
    public List<Arc> arcs;

    /**
     * Constructs a PetriNet with places, transition and arcs
     *
     * @param p the list of places
     * @param t the list of transitions
     * @param a the list of arcs
     */
    public PetriNet(List<Place> p, List<Transition> t, List<Arc> a){
        this.places = p;
        this.transitions = t;
        this.arcs = a;
    }

    /**
     * A method to add a place to an existing petrinet
     * @param p the place to add to the petrinet
     */
    public void addPlace(Place p){
        this.places.add(p);
    }

    /**
     * A method to delete a place to an existing petrinet
     * @param p the place to delete from the petrinet
     */
    public void deletePlace(Place p){
        this.places.remove(p);
    }

    /**
     * A method to add a transition to an existing petrinet
     * @param t the transition to add to the petrinet
     */
    public void addTransition(Transition t){
        this.transitions.add(t);
    }

    /**
     * A method to delete a transition to an existing petrinet
     * @param t the transition to delete from the petrinet
     */
    public void deleteTransition(Transition t){
        this.transitions.remove(t);
    }

    /**
     * A method to add an arc to an existing petrinet
     * @param a the arc we want to add to the petrinet
     */
    public void addArc(Arc a){
        this.arcs.add(a);
    }

    /**
     * A method to delete an arc from an existing petrinet
     * @param a the arc to delete from the petrinet
     */
    public void deleteArc(Arc a){
        this.arcs.remove(a);
    }

    /**
     * A method to get all the incoming arcs from a given transition
     * @param t the transition which we want to get the incoming arcs
     * @return a list of the incoming arcs
     */
    public List<Arc> getIncomingArcs(Transition t){
        List<Arc> results = new ArrayList<Arc>();

        for (Arc arc : this.arcs) {
            if (arc.getDestination().equals(t)) {
                results.add(arc);
            }
        }
        return results;
    }

    /**
     * A method to get all the outcoming arcs from a given transition
     * @param t the transition which we want to get the outcomings arcs
     * @return a list of the outcomings arcs
     */
    public List<Arc> getOutgoingArcs(Transition t){
        List<Arc> results = new ArrayList<Arc>();

        for (Arc arc : this.arcs) {
            if (arc.getSource().equals(t)) {
                results.add(arc);
            }
        }
        return results;
    }

    public static void main(String[] args){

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
    }
}