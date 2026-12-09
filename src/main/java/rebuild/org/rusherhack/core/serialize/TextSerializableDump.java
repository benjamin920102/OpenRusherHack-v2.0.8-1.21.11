package rebuild.org.rusherhack.core.serialize;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/core/serialize/TextSerializable.class
public final class TextSerializableDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "org/rusherhack/core/serialize/TextSerializable", "Ljava/lang/Object;Lorg/rusherhack/core/serialize/ISerializable<Ljava/lang/String;>;", "java/lang/Object", new String[] { "org/rusherhack/core/serialize/ISerializable" });

classWriter.visitSource("TextSerializable.java", null);

classWriter.visitEnd();

return classWriter.toByteArray();
}
}
