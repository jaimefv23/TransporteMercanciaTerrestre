package Mappers;

/**
 *
 * @author tolan
 */
import org.bson.types.ObjectId;

public final class ConvertidorId {

    private ConvertidorId() {
    }

    public static ObjectId aObjectId(String id) {
        return (id != null && ObjectId.isValid(id)) ? new ObjectId(id) : null;
    }

    public static String aTexto(ObjectId id) {
        return id == null ? null : id.toHexString();
    }
}
