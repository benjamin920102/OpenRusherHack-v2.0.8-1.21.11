package rebuild.org.newsclub.lib.junixsocket.common;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/newsclub/lib/junixsocket/common/package-info.class
public final class package_002dinfoDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_ABSTRACT | ACC_INTERFACE | ACC_SYNTHETIC, "org/newsclub/lib/junixsocket/common/package-info", null, "java/lang/Object", null);

classWriter.visitSource("package-info.java", null);

classWriter.visitEnd();

return classWriter.toByteArray();
}
}
