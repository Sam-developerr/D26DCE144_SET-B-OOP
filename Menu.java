package kitchen.model;

    public final class Menu{
    private Menu(){

    }

    publicc static int price(String item)throws ItemUnavailableException{
        switch(item){
            case"Pizza";
            return 300;

            case"Pasta";
            return 250;

            case"Soup";
            return 150;

            default:
                throws new ItemUnavailableException(item);
        }
    }
}