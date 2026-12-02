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

public class an5NetworkJsonDes extends ValueDeserializer<an5Network> {
  /* private static final long serialVersionUID = 1L;
  public an5NetworkJsonDeser(Class<an5Object> t) {
    super(t);
  }
  public an5NetworkJsonDeser() {
    this(null);
  } */
  @Override
  public an5Network deserialize(JsonParser jp, DeserializationContext cxt) throws JacksonException {
    JsonNode node = cxt.readTree(jp);
    an5Network res = new an5Network(node);
    return res;
  }
}
