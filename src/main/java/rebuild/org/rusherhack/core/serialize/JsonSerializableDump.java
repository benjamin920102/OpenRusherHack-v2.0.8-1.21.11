package rebuild.org.rusherhack.core.serialize;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/core/serialize/JsonSerializable.class
public final class JsonSerializableDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "org/rusherhack/core/serialize/JsonSerializable", "Ljava/lang/Object;Lorg/rusherhack/core/serialize/ISerializable<Lcom/google/gson/JsonElement;>;", "java/lang/Object", new String[] { "org/rusherhack/core/serialize/ISerializable" });

classWriter.visitSource("JsonSerializable.java", null);

classWriter.visitEnd();

return classWriter.toByteArray();
}
}
