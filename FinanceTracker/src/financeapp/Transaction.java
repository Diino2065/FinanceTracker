package financeapp;

import org.bson.Document;
import org.bson.types.ObjectId;

public class Transaction
{

private String type;
private double amount;
private String description;

    private ObjectId id; // za brisanje je potreaban ovaj podatak i ispod u konstruktoru je prvi


public Transaction(ObjectId id, String type, double amount, String description) {
    this.type = type;
    this.amount = amount;
    this.description = description;
    this.id = id;
}


    public Document toDocument () {
        Document doc = new Document("_id", id)
                .append("type",type)
                .append("amount", amount)
                .append("description", description);
       return doc;

    }



    public String getType () {
        return type;
    }
    public double getAmount () {
        return amount;
    }
    public String getDescription () {
        return description;
    }

    public ObjectId getId () {
        return id;
    }

}