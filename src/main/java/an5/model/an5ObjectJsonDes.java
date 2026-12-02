/**
 @what Class to support Jackson JSON deserializer
 
 @note Should replace an5ConstructArguments
 
 @author John Hartley - Graphica Software/Dokmai Pty Ltd
*/
package an5.model;

import java.io.IOException;

import tools.jackson.core.JsonParser;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.ValueDeserializer;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.deser.std.StdDeserializer;

public class an5ObjectJsonDes extends ValueDeserializer<an5Object> {
  private static final long serialVersionUID = 1L;
  /* public an5ObjectJsonDeser(Class<an5Object> t) {
    super(t);
  }
  public an5ObjectJsonDeser() {
    this(null);
  } */
  @Override
  public an5Object deserialize(JsonParser jp, DeserializationContext cxt) throws JacksonException {
    JsonNode node = cxt.readTree(jp);
    return new an5Object(node);  
  }
}
