package rebuild.com.github.weisj.jsvg.rh.renderer.animation;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/renderer/animation/package-info.class
public final class package_002dinfoDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_ABSTRACT | ACC_INTERFACE | ACC_SYNTHETIC, "com/github/weisj/jsvg/rh/renderer/animation/package-info", null, "java/lang/Object", null);

classWriter.visitSource("package-info.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Lorg/osgi/annotation/bundle/Export;", false);
annotationVisitor0.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
