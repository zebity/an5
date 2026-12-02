package an5.model;

import tools.jackson.databind.DeserializationFeature;
import tools.jackson.databind.ValueDeserializer;
import tools.jackson.databind.ValueSerializer;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.SerializationFeature;
import tools.jackson.databind.module.SimpleModule;


public class an5JSONSerDeser {
	private static ObjectMapper objectMapper = new ObjectMapper();
	// SimpleModule module = new SimpleModule("an5ObjectJSONSerializer");
	private static SimpleModule module = new SimpleModule();
	private static boolean stage1 = stage1Init();
	private static boolean stage2 = false;
	
	static boolean stage1Init() {
	  module.addSerializer(an5Object.class, new an5ObjectJsonSer());
	  module.addSerializer(an5Element.class, new an5ElementJsonSer());
	  module.addSerializer(an5Network.class, new an5NetworkJsonSer());
	  module.addDeserializer(an5Object.class, new an5ObjectJsonDes());
	  module.addDeserializer(an5Element.class, new an5ElementJsonDes());
	  module.addDeserializer(an5Network.class, new an5NetworkJsonDes());
	  return true;
	}
	
	public static void addSerDeser(Class forClass, ValueSerializer<?> ser, ValueDeserializer<?> deser) {
	  module.addSerializer(forClass, ser);
	  module.addDeserializer(forClass, deser);
	}
	public static boolean stage2Init() {
          objectMapper = JsonMapper.builder()
	   .addModule(module)
	   .configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false)
	   .configure(SerializationFeature.INDENT_OUTPUT, true)
	   .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
           .build();
	  stage2 = true;
	  return stage2;
	}
	public static ObjectMapper mapper() {
	  return objectMapper;
	}
}
