package main;

public class EmptyingArc extends Arc {
    /**
     * Constructs an arc with weight, a source and a destination
     *
     * @param w the weight of the arc
     * @param s the source of the arc (a Node)
     * @param d the destination of the arc (a Node)
     */
    public EmptyingArc(int w, Node s, Node d) {
        super(w, s, d);
    }
    //TODO: We must not be able to create a emptying arc going from a transition to a place (only from a place to a transition)

    /**
     * A method to know if a emptying arc is active (if there is at least one token in the source place)
     *
     * @return a boolean that indicate if the emptying arc is active
     */
    @Override
    public boolean isActive(){
        Place source = (Place) this.getSource();
        return source.getTokens() > 0;
    }

    /**
     * A method to consume the tokens when the arc is activated. In the case of an emptying arc, remove all tokens.
     */
    @Override
    public void consume(){
        Place source = (Place) this.getSource();
        source.setTokens(0);
    }
}
