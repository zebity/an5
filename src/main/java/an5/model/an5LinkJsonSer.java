/**
  @what Class to support Jackson JSON serializer
 
 @note Should replace an5ConstructArguments
 
 @author John Hartley - Graphica Software/Dokmai Pty Ltd
*/
package an5.model;

import java.io.IOException;

import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ser.std.StdSerializer;

public class an5LinkJsonSer extends an5ObjectJsonSer {
  private static final long serialVersionUID = 1L;
  public an5LinkJsonSer(Class<an5Object> t) {
    super(t);
  }
  public an5LinkJsonSer() {
    this(null);
  }
  @Override
  public void serialize(an5Object val, JsonGenerator gen, SerializationContext provider) {
	an5Link vo = (an5Link)val;
	gen.writeStartObject();
	gen.writeStringProperty("an5name", vo.an5name);
	gen.writeName("extends");
    super.serialize(val, gen, provider);
	gen.writeEndObject();
  }
}
