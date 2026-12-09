package rebuild.com.github.weisj.jsvg.rh.renderer;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/renderer/PlatformSupport$TargetSurface.class
public final class PlatformSupport$TargetSurfaceDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "com/github/weisj/jsvg/rh/renderer/PlatformSupport$TargetSurface", null, "java/lang/Object", null);

classWriter.visitSource("PlatformSupport.java", null);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/renderer/PlatformSupport$TargetSurface", "com/github/weisj/jsvg/rh/renderer/PlatformSupport", "TargetSurface", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "repaint", "()V", null, null);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
