package rebuild.com.github.weisj.jsvg.rh.nodes.prototype;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/nodes/prototype/HasGeometryContext.class
public final class HasGeometryContextDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "com/github/weisj/jsvg/rh/nodes/prototype/HasGeometryContext", null, "java/lang/Object", new String[] { "com/github/weisj/jsvg/rh/nodes/prototype/Transformable", "com/github/weisj/jsvg/rh/nodes/prototype/HasClip", "com/github/weisj/jsvg/rh/nodes/prototype/HasFilter" });

classWriter.visitSource("HasGeometryContext.java", null);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/nodes/prototype/HasGeometryContext$ByDelegate", "com/github/weisj/jsvg/rh/nodes/prototype/HasGeometryContext", "ByDelegate", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitEnd();

return classWriter.toByteArray();
}
}
