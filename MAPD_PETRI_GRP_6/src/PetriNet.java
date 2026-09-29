import java.util.ArrayList;
import java.util.List;

public class PetriNet {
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
        PetriNet petrinet = new PetriNet(new ArrayList<Place>(), new ArrayList<Transition>(), new ArrayList<Arc>());

        Place p1 = new Place(3);
        Place p2 = new Place(0);
        Transition t1 = new Transition(petrinet);
        Arc a1 = new Arc(3, p1, t1);
        Arc a2 = new Arc(3, t1, p2);

        petrinet.addPlace(p1);
        petrinet.addPlace(p2);
        petrinet.addTransition(t1);
        petrinet.addArc(a1);
        petrinet.addArc(a2);

        System.out.println("Nombre de jetons dans p1 avant tirage : " + p1.getTokens());
        System.out.println("Nombre de jetons dans p2 avant tirage : " + p2.getTokens());

        /*       Configuration initiale :
         *      3*  --3-->  ||  --3-->  *0
         */

        if (t1.isFirable()){
            System.out.println("La transition t1 est tirable, feu !");
            t1.fire();
        } else {
            System.out.println("La transition t1 n'est pas tirable. Rien ne se passe");
        }

        System.out.println("Nombre de jetons dans p1 après tirage : " + p1.getTokens());
        System.out.println("Nombre de jetons dans p2 après tirage : " + p2.getTokens());
    }
}