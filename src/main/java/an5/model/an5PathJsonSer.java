/**
  @what Class to support Jackson JSON serializer
 
 @note Should replace an5ConstructArguments
 
 @author John Hartley - Graphica Software/Dokmai Pty Ltd
*/
package an5.model;

import java.io.IOException;

import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.SerializationContext;

public class an5PathJsonSer extends an5ObjectJsonSer {
  private static final long serialVersionUID = 1L;
  public an5PathJsonSer(Class<an5Object> t) {
    super(t);
  }
  public an5PathJsonSer() {
    this(null);
  }
  @Override
  public void serialize(an5Object val, JsonGenerator gen, SerializationContext provider) {
	an5Path vo = (an5Path)val;
    gen.writeStartObject();
    gen.writeStringProperty("an5name", vo.an5name);
    gen.writeArrayPropertyStart("pathList");
    for (an5Object o : vo.path.values()) {
      /* Write out each item in list */
    }
    gen.writeEndArray();
    gen.writeEndObject();
  }
}
