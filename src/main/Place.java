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
        if(t<0){
            throw new IllegalArgumentException("You can't have an place with a negative amount of token.");
        }
        this.tokens = t;
    }

    /**
     * A method to add tokens to an existing place
     *
     * @param n the number of tokens to add in the place
     */
    public void addTokens(int n){
        if(n<0){
            throw new IllegalArgumentException("You can't add a negative amount of token.");
        }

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
        if(n<0){
            throw new IllegalArgumentException("You can't remove a negative amount of token.");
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
