package rebuild.org.newsclub.net.unix;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/newsclub/net/unix/AFServerSocket$Constructor.class
public final class AFServerSocket$ConstructorDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "org/newsclub/net/unix/AFServerSocket$Constructor", "<A:Lorg/newsclub/net/unix/AFSocketAddress;>Ljava/lang/Object;", "java/lang/Object", null);

classWriter.visitSource("AFServerSocket.java", null);

classWriter.visitInnerClass("org/newsclub/net/unix/AFServerSocket$Constructor", "org/newsclub/net/unix/AFServerSocket", "Constructor", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "newInstance", "(Ljava/io/FileDescriptor;)Lorg/newsclub/net/unix/AFServerSocket;", "(Ljava/io/FileDescriptor;)Lorg/newsclub/net/unix/AFServerSocket<TA;>;", new String[] { "java/io/IOException" });
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/eclipse/jdt/annotation/NonNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
