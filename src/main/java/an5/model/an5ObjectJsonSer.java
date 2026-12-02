/**
  @what Class to support Jackson JSON serializer
 
 @note Should replace an5ConstructArguments
 
 @author John Hartley - Graphica Software/Dokmai Pty Ltd
*/
package an5.model;

import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ser.std.StdSerializer;

public class an5ObjectJsonSer extends StdSerializer<an5Object> {
  private static final long serialVersionUID = 1L;
  public an5ObjectJsonSer(Class<an5Object> t) {
    super(t);
  }
  public an5ObjectJsonSer() {
    this(null);
  }
  @Override
  public void serialize(an5Object val, JsonGenerator gen, SerializationContext provider) {
    gen.writeStartObject();
    gen.writeStringProperty("an5name", val.an5name);
    // gen.writeStartObject();
    gen.writeBooleanProperty("goalSpec", val.goalSpec);
    gen.writeBooleanProperty("mandatory", val.mandatory);
    gen.writeStringProperty("GUID", val.getGUID());
    if (val.persistentUniqueId[0] != null) {
      gen.writeArrayPropertyStart("persistentUniqueId");
      gen.writeArray(val.persistentUniqueId, 0, val.persistentUniqueId.length);
    }
    /* for (an5VariableInstance var: val.AN5AT_classes.values()) {
      var.	
    } */
    // gen.writeEndObject();
    gen.writeEndObject();
  }
}
