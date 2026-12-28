import React, { ReactNode } from "react";

interface Props {
  //text: string;
  // children: string; // to pass string as content of <alert>
  children: ReactNode; //to pass html instead of string
  onClose: () => void;
}

const Alert = ({ children, onClose }: Props) => {
  return (
    <div className="alert alert-primary alert-dismissable">
      {children}
      <button
        type="button"
        className="btn-close"
        data-bs-dismiss="alert"
        aria-label="Close"
        onClick={onClose}
      ></button>
    </div>
  );
};

export default Alert;
