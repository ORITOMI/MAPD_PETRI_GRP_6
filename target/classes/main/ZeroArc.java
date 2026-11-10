package main;

import exception.ImpossibleEmptyingArcException;
import exception.ImpossibleZeroArcException;

public class ZeroArc extends Arc{

    /**
     * Constructs an arc with weight, a source and a destination
     *
     * @param w the weight of the arc
     * @param s the source of the arc (a Node)
     * @param d the destination of the arc (a Node)
     */
    public ZeroArc(int w, Node s, Node d) throws ImpossibleZeroArcException {
        super(w, s, d);
        if (s.getClass()== Transition.class||d.getClass()== Place.class){
            throw new ImpossibleZeroArcException("It is impossible to create an ZeroArc with a transition as the source or a place as the destination.");
        }

    }

    /**
     * A method to know if a zero arc is active (if there is no tokens in the source place)
     *
     * @return a boolean that indicate if the zero arc is active
     */
    @Override
    public boolean isActive(){
        Place source = (Place) this.getSource();
        return source.getTokens() == 0;
    }

    /**
     * A method to consume the tokens when the arc is activated. In the case of a zero arc, do nothing.
     */
    @Override
    public void consume(){

    }
}
