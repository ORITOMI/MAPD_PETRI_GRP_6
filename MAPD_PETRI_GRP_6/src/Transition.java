public class Transition implements Node {
    private PetriNet petriNet;
    /**
     * Constructs a transition in a given petrinet
     */
    public Transition(){

    }

    /**
     * A method that returns if a given transition is firable or not
     *
     * @return a boolean that indicate if the transition is firable
     */
    public boolean isFirable(){
        return false;
    }

    /**
     * A method to fire a transition
     */
    public void fire(){

    }
}
