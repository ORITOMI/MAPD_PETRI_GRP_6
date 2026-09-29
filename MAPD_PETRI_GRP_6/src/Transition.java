import java.util.ArrayList;
import java.util.List;

public class Transition implements Node {
    private PetriNet petriNet;
    /**
     * Constructs a transition in a given petrinet
     *
     * @param p the related petrinet
     */
    public Transition(PetriNet p){
        this.petriNet = p;
    }

    /**
     * A method that returns if a given transition is firable or not
     *
     * @return a boolean that indicate if the transition is firable
     */
    public boolean isFirable(){
        List<Arc> incomingArcs = petriNet.getIncomingArcs(this);
        boolean result = true;

        for (Arc arc : incomingArcs) {
            Place linkedPlace = (Place) arc.getSource();
            if (linkedPlace.getTokens() < arc.getWeight()) {
                result = false;
                break;
            }
        }

        return result;
    }

    /**
     * A method to fire a transition
     */
    public void fire(){
        List<Arc> incomingArcs = petriNet.getIncomingArcs(this);
        List<Arc> outgoingArcs = petriNet.getOutgoingArcs(this);

        for (Arc arc : incomingArcs) {
            Place linkedPlace = (Place) arc.getSource();
            linkedPlace.removeTokens(arc.getWeight());
        }

        for (Arc arc : outgoingArcs) {
            Place linkedPlace = (Place) arc.getDestination();
            linkedPlace.addTokens(arc.getWeight());
        }
    }
}
