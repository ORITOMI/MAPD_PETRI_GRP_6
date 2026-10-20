package main;

import exception.RemoveTokensException;

public class Place implements Node {
    private int tokens;

    /**
     * Constructs a place with a number of tokens
     *
     * @param t the number of tokens in the place
     */
    public Place(int t){
        this.tokens = t;
    }

    /**
     * A method to add tokens to an existing place
     *
     * @param n the number of tokens to add in the place
     */
    public void addTokens(int n){
        this.tokens += n;
    }

    /**
     * A method to remove tokens from an existing place
     *
     * @param n the number of tokens to remove in the place
     */
    public void removeTokens(int n) throws RemoveTokensException {
        if (n>this.tokens){
            throw new RemoveTokensException("There is not enough tokens in order to remove them");
        }
        this.tokens -= n;
    }

    /**
     * A method to get the number of tokens from an existing place
     *
     * @return n the number of tokens in the place
     */
    public int getTokens(){
        return this.tokens;
    }

    /**
     * A method to set the number of tokens in an existing place
     */
    public void setTokens(int n){
        this.tokens = n;
    }
}
