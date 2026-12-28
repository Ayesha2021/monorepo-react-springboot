import React, { ReactNode } from "react";
import Alert from "./Alert";
/*onClick function passed from outside App.tsx */
interface Props {
  children: ReactNode;
  /* color?: string color is option ?  --| union operator */
  color?: "primary" | "secondary" | "danger" | "success";
  onClick: () => void;
}

const Button = ({ children, color = "primary", onClick }: Props) => {
  return (
    /*<button className={"btn btn-" + color} onClick={onClick}>
      {children}
    </button>*/
    <button
      className="alert alert-warning alert-dismissible fade show"
      role="alert"
      onClick={onClick}
    >
      {children}
    </button>
  );
};

export default Button;
